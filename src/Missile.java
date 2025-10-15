import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;
import bagel.util.Vector2;

/** This class is used to instantiate missiles (either fireballs or bullets) which are entities and can be fired
 */
public class Missile extends Entity{
    private double damageRate;
    private String missileType;
    private final Vector2 step;

    /** This method can be used to instantiate a missile given properties
     * @param entityPos current position of the missile
     * @param game copy of game object
     * @param speed the speed at which the missile moves towards the target
     * @param damageRate how much damage the player must take upon one hit
     * @param missileType fireball or bullet
     * @param missileImage image of the missile according to
     * @param target Point towards which the missile should move
     */
    public Missile(Point entityPos, ShadowDungeon game, double speed, double damageRate, String missileType, Image missileImage, Point target) {
        super(entityPos, game, missileImage);
        this.damageRate = damageRate;
        this.missileType = missileType;

        /* In which direction and how much to step everytime */
        this.step = target.asVector().sub(getPos().asVector()).normalised().mul(speed);
    }

    /** This metho moves the missile one step towards the target
     */
    public void move(){
        Vector2 start = getPos().asVector();
        Vector2 nextPos = start.add(step);
        setPos(nextPos.asPoint());
    }

    /** This method handles logic upon impact with obstacle/player/boundary, moves and renders the missile in the room
     */
    public void update(){

        Player player = getGame().getPlayer();
        Room currentRoom = getGame().getCurrentRoom();

        if(missileType.equals("fireball")){

            if (this.touches(player)) {
                /* Upon destruction, it damages player and reduces health of player */
                destroy();
                player.setHealth(player.getHealth() - damageRate);
            }

        } else if (missileType.equals("bullet")) {
            /* Check if bullet hits a destroyable and perform any action */
            impactOnDestroyable();
        }

        if(collidesWithObstacleNotDestroyable(getPos())){
            destroy();
        }

        /* If missile hits boundary then destroy */
        Rectangle missileBox = this.getImage().getBoundingBoxAt(getPos());
        if(missileBox.left() < 0 || missileBox.top() < 0 || missileBox.right() > getGame().getConfig()
                .getPropInt("window.width") || missileBox.bottom() > getGame().getConfig()
                .getPropInt("window.height")){
            destroy();
        }

        /* Keep moving the missile as long as it is not touching anything */
        move();
        super.update();
    }

    /** This method destroys missile if it is colliding with any destroyable in the Room and calls uponHit method of
     * the other destroyable object which had come in contact with the missile
     */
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

    /** This method is used to destroy the missile
     */
    public void destroy(){
        getGame().getCurrentRoom().removeEntity(this);
    }

    /** This method checks whether the given Point collides with an obstacle that is not destroyable
     * @param pos Point that is to be checked for collision
     * @return returns whether the given Point collides with an obstacle that is not destroyable
     */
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
