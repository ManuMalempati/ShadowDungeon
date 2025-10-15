import bagel.Image;
import bagel.util.Point;
import bagel.util.Vector2;
import java.util.ArrayList;

/** This class is used to instantiate KeyBulletKin objects that are enemies and can be destroyed
 */
public class KeyBulletKin extends Enemy implements Destroyable{
    private final double speed;
    private final double damageOnContact = 0.2;
    private final ArrayList<Point> pathPoints;
    private final ShadowDungeon game = getGame();
    private int currentTarget = 1; // Which point to go to next

    /** This method is used to instantiate a KeyBulletKin given properties, behaving like ane enemy that can be destroyed
     * @param game copy of game
     * @param entitySprite image of KeyBulletKin
     * @param speed rate at which the KeyBulletKin moves
     * @param health starting health of the KeyBulletKin
     * @param pathPoints the points that the KeyBulletKin must follow
     */
    public KeyBulletKin(ShadowDungeon game, Image entitySprite, double speed, double health, ArrayList<Point> pathPoints){
        super(pathPoints.get(0), game, entitySprite, health);
        this.speed = speed;
        this.pathPoints = pathPoints;
    }


    /** This method moves the key and calls the enemy's update method to make the KeyBulletKin behave like an enemy
     * @param room the room that this KeyBulletKin resides in
     */
    public void update(Room room){

        // If not collected yet, we display the image
        moveKey();
        super.update();
    }

    /** This method is used to move the KeyBulletKin towards the next target within the pathPoints according to the
     * given stepSize.
     */
    private void moveKey(){
        if(getPos().distanceTo(pathPoints.get(currentTarget)) < 0.5){
            currentTarget = (currentTarget+1) % pathPoints.size();
        }

        Vector2 start = new Vector2(getPos().x, getPos().y);
        Vector2 dest = new Vector2(pathPoints.get(currentTarget).x, pathPoints.get(currentTarget).y);

        // Which direction we should move, by subtracting vectors
        Vector2 direction = dest.sub(start);
        Vector2 normDirection = direction.normalised();

        // Add to vector according to speed
        // Make sure not to overshoot the targetPoint
        double stepSize = Math.min(speed, direction.length());
        Vector2 stepVector = normDirection.mul(stepSize);
        start = start.add(stepVector);

        // Set new position after adding
        setPos(start.asPoint());
    }

    /** This method reduces the health of the KeyBulletKin given the damageRate and spawns a key when killed (health
     * goes below 0)
     * @param damageRate how much damage is the destroyable entity taking on this hit
     */
    @Override
    public void uponHit(double damageRate) {
        setHealth(getHealth() - damageRate);
        if(getHealth() <= 0){
            getGame().getCurrentRoom().addEntity(new Key(getPos(), getGame()));
        }
    }
}
