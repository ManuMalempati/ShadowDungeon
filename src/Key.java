import bagel.Image;
import bagel.util.Point;

/** This class is used to instantiate key objects that are entities and have special functionality
 */
public class Key extends Entity {
    private boolean collectedStatus;
    private final ShadowDungeon game = getGame();

    /** This method is used to instantiate a Key entity that can be collected
     * @param entityPos position of key within the room
     * @param game copy of game object
     */
    public Key(Point entityPos, ShadowDungeon game){
        super(entityPos, game, new Image("./res/key.png"));
        this.collectedStatus = false;
    }

    /** THis method is used to check whether the key has been collected or not
     * @return returns whether the key has been collected or not
     */
    public boolean getCollectedStatus(){
        return this.collectedStatus;
    }

    /** This method is used to set the key's collectedStatus to true
     */
    protected void setCollectedStatus(){
        this.collectedStatus = true;
    }

    /** This method renders, the key object and runs some logic when key is collected
     */
    public void update(){

        // If player touches keyFob and keyFob hasn't been collected, update keyCount
        if(game.getPlayer().touches(this) && !this.getCollectedStatus()){
            this.setCollectedStatus();
            game.getPlayer().setKeyCount(game.getPlayer().getKeyCount() + 1);
        }

        // If not collected yet, we display the image
        if(!collectedStatus){
            super.update();
        }
    }
}
