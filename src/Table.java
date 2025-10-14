import bagel.Image;
import bagel.util.Point;

/** This class is used to create a table object that acts as an obstacle and can be destroyed by player
 */
public class Table extends Obstacle implements Destroyable{

    /** This method is used to instantiate a table object at a specific position in the room
     * @param position Point at which the table must be placed
     * @param game a copy of game object to work with
     */
    public Table(Point position, ShadowDungeon game) {
        super(position, new Image("./res/table.png"), game);
    }

    /** This method is used to remove the table when hit by a bullet from the player
     * @param damageRate how much damage is the destroyable entity taking on this hit
     */
    @Override
    public void uponHit(double damageRate) {
        // Upon 1 hit, table is destroyed
        getGame().getCurrentRoom().removeEntity(this);
    }
}
