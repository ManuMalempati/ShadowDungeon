import bagel.Image;
import bagel.util.Point;
import bagel.util.Rectangle;

public class Entity {
    private Point entityPos;
    private final ShadowDungeon game;
    private Image image;

    public Entity(Point entityPos, ShadowDungeon game, Image entitySprite){
        this.entityPos = entityPos;
        this.game = game;
        this.image = entitySprite;
    }

    public Point getPos(){
        return this.entityPos;
    }

    public void setPos(Point entityPos) {
        this.entityPos = entityPos;
    }

    public ShadowDungeon getGame() {
        return game;
    }

    protected Image getImage(){
        return this.image;
    }

    protected void setImage(Image entitySprite){
        this.image = entitySprite;
    }

    // Check if image is in contact with another entity
    public <T extends Entity> boolean touches(T entity){

        Rectangle entityBox = ((Entity) entity).getImage().getBoundingBoxAt(((Entity) entity).getPos());
        Rectangle thisEntityBox = this.getImage().getBoundingBoxAt(this.getPos());

        return entityBox.intersects(thisEntityBox);
    }

    public void update(){
        image.draw(this.entityPos.x, this.entityPos.y);
    }

}
