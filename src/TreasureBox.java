import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/** This class is used to create TreasureBoxes which are entities that the player can interact with
 */
public class TreasureBox extends Entity {
    private final int coins;
    private boolean collectedStatus;
    private final ShadowDungeon game = getGame();

    /** This method is used to instantiate TreasureBoxes which are entities that the player can collect coins from
     * according to the coins specified in the properties
     * @param entityPos the position of the treasureBox
     * @param game a copy of the game object
     * @param image image of the treasureBox
     * @param coins how much coins the player must gain upon collection of treasure boxs
     */
    public TreasureBox(Point entityPos, ShadowDungeon game, Image image, int coins){
        super(entityPos, game, image);
        this.coins = coins;
        this.collectedStatus = false;
    }

    protected int getCoins() {
        return coins;
    }

    protected boolean getCollectedStatus() {
        return collectedStatus;
    }

    public void setCollectedStatus(boolean collectedStatus) {
        this.collectedStatus = collectedStatus;
    }

    public void update(Input input){

        if (game.getPlayer().touches(this) && input.wasPressed(Keys.valueOf("K")) && !this.getCollectedStatus()
        && game.getPlayer().getKeyCount() > 0) {

            // Don't need to render this anymore
            this.setCollectedStatus(true);

            // Use a key
            game.getPlayer().setKeyCount(game.getPlayer().getKeyCount() - 1);

            // Increase coin count for player
            game.getPlayer().setCoins(game.getPlayer().getCoins() + this.getCoins());
        }

        if(!collectedStatus){
            super.update();
        }

    }
}
