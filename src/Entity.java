import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

/** Class used to instantiate an entity in the game with a position and image that is rendered on the screen
 */
public class Entity {
    private Point entityPos;
    private final ShadowDungeon game;
    private Image image;

    /** This method is used help instantiate an entity with a specified position, game copy and image
     * @param entityPos position of the entity
     * @param game copy of game object
     * @param entitySprite image of entity
     */
    public Entity(Point entityPos, ShadowDungeon game, Image entitySprite){
        this.entityPos = entityPos;
        this.game = game;
        this.image = entitySprite;
    }

    /** method that returns the current position of the entity
     * @return returns the current position of the entity
     */
    public Point getPos(){
        return this.entityPos;
    }

    /** method that sets the position of the entity
     * @param entityPos the new position of the entity
     */
    public void setPos(Point entityPos) {
        this.entityPos = entityPos;
    }

    /** method that returns a copy of the game
     * @return returns a copy of the game
     */
    public ShadowDungeon getGame() {
        return game;
    }

    /** method that returns the image of the entity
     * @return returns the current image of the entity
     */
    public Image getImage(){
        return this.image;
    }

    /** method that sets the image of the entity
     * @param entitySprite the new image of the entity
     */
    protected void setImage(Image entitySprite){
        this.image = entitySprite;
    }

    /** This method is used to check if another entity touches this entity
     * @param entity the other entity
     * @return boolean returns whether the other entity touches this entity
     * @param <T> Entity the other object must be of type entity
     */
    public <T extends Entity> boolean touches(T entity){

        Rectangle entityBox = entity.getImage().getBoundingBoxAt(entity.getPos());
        Rectangle thisEntityBox = this.getImage().getBoundingBoxAt(this.getPos());

        return entityBox.intersects(thisEntityBox);
    }

    /** This method is used to render/draw the entity on the screen
     */
    public void update(){
        image.draw(this.entityPos.x, this.entityPos.y);
    }

}
