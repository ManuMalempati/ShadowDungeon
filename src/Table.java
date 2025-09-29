import bagel.Image;
import bagel.util.Point;

public class Table extends Obstacle implements Destroyable{

    public Table(Point position, ShadowDungeon game) {
        super(position, new Image("./res/table.png"), game);
    }

    @Override
    public void uponHit(double damageRate) {
        // Upon 1 hit, table is destroyed
        getGame().getCurrentRoom().removeEntity(this);
    }
}
