import bagel.Image;
import bagel.util.Point;

/** This class is used to instantiate river objects that are entities and deal damage to player upon contact
 */
public class River extends Entity {
    private final ShadowDungeon game = this.getGame();
    private final Player player = game.getPlayer();

    /** This method is used to instantiate a River at a given position
     * @param position location of the river within the room
     * @param image image of the river
     * @param game copy of the game object
     */
    public River(Point position, Image image, ShadowDungeon game) {
        super(position, game, image);
    }

    /** This method is used to render object on the screen and reduce health of player in case of contact
     */
    public void update(){

        // If playerSprite touches the river, then we reduce health.
        if(player.touches(this) && (!player.getPlayerType().equals("marine"))){
            player.setHealth(player.getHealth() - game.getConfig().getPropDouble("riverDamagePerFrame"));
        }

        // Draw image
        super.update();

    }

}
