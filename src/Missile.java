import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;
import bagel.util.Vector2;

public class Missile extends Entity{
    private double damageRate;
    private String missileType;
    private final Vector2 step;

    public Missile(Point entityPos, ShadowDungeon game, double speed, double damageRate, String missileType, Image missileImage, Point target) {
        super(entityPos, game, missileImage);
        this.damageRate = damageRate;
        this.missileType = missileType;

        // In which direction and how much to step everytime
        this.step = target.asVector().sub(getPos().asVector()).normalised().mul(speed);
    }

    public void move(){
        Vector2 start = getPos().asVector();
        Vector2 nextPos = start.add(step);
        setPos(nextPos.asPoint());
    }

    public void update(){

        Player player = getGame().getPlayer();
        Room currentRoom = getGame().getCurrentRoom();

        if(missileType.equals("fireball")){

            // If fireball touches player, reduce health
            if (this.touches(player)) {
                // Upon destruction, it damages player and reduces health
                destroy();
                player.setHealth(player.getHealth() - damageRate);
            }

        } else if (missileType.equals("bullet")) {
            // Check if bullet hits a destroyable and perform any action
            impactOnDestroyable();
        }

        // If missile hits obstacle then destroy
        if(collidesWithObstacleNotDestroyable(getPos())){
            destroy();
        }

        // If missile hits boundary then destroy
        // 1. Check if player is going outside the window range
        Rectangle missileBox = this.getImage().getBoundingBoxAt(getPos());
        if(missileBox.left() < 0 || missileBox.top() < 0 || missileBox.right() > getGame().getConfig()
                .getPropInt("window.width") || missileBox.bottom() > getGame().getConfig()
                .getPropInt("window.height")){
            destroy();
        }

        // Keep moving the missile as long as it is not touching anything
        move();
        super.update();
    }

    // Check if bullet in the room is colliding with any destroyable in the Room
    public void impactOnDestroyable(){
        for(Entity entity: getGame().getCurrentRoom().getEntities()){
            if(entity instanceof Destroyable destroyable){
                if(this.touches(entity)){
                    destroy();
                    destroyable.uponHit(damageRate);
                    break;
                }
            }
        }

    }


    public void destroy(){
        getGame().getCurrentRoom().removeEntity(this);
    }

    public boolean collidesWithObstacleNotDestroyable(Point pos){

        for(Entity entity: getGame().getCurrentRoom().getEntities()){
            if(entity instanceof Obstacle obstacle && (!(obstacle instanceof Destroyable))){
                if(obstacle instanceof Door door && door.getImageShownOpen()){
                    continue;
                }
                if(obstacle.touches(this)){
                    return true;
                }
            }
        }

        return false;
    }
}
