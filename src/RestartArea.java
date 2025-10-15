import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/** This class is used to instantiate a restart area object that is an entity which allows players to restart game
 * when in contact with the restart area
 */
public class RestartArea extends Entity{
    private final ShadowDungeon game = this.getGame();
    private final Player player = game.getPlayer();

    /** This method is used to instantiate the Restart Area using the given position, image and game copy
     * @param position the point at which the restart area is located within the room
     * @param image image of restart area
     * @param game copy of game object
     */
    public RestartArea(Point position, Image image, ShadowDungeon game) {
        super(position, game, image);
    }

    /** This method displays the restart area and restarts game if player is in contact with the area and presses
     * ENTER
     * @param input input object to track the input of the user
     */
    public void update(Input input) {

        // If player touches and key is pressed, restart game.
        if(player.touches(this) && input.wasPressed(Keys.valueOf("ENTER"))){
            game.restartGame();
        }

        // Draw image
        super.update();

    }

}
