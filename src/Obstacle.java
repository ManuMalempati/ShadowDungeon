import bagel.Image;
import bagel.util.Point;

/** This class instantiates an entity through which the player cannot pass
 */
public class Obstacle extends Entity {

    private final ShadowDungeon game = this.getGame();

    /** This method can be used to instantiate an obstacle given the position, image and game copy
     * @param position the position of the obstacle
     * @param image the image of the obstacle
     * @param game a copy of the game object
     */
    public Obstacle(Point position, Image image, ShadowDungeon game) {
        super(position, game, image);
    }

    /** This method renders the obstacle on the screen
     */
    public void update(){
        this.getImage().draw(this.getPos().x, this.getPos().y);
    }

    /**
     * @param player the player object to check if they are touching this obstacle
     * @return boolean returns whether the player touches the obstacle or not
     */
    public boolean collidesWith(Player player) {
        return player.touches(this);
    }

}
