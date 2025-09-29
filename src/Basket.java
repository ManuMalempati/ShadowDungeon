import bagel.Image;
import bagel.util.Point;

public class Basket extends Obstacle implements Destroyable{
    private final int coins;

    public Basket(Point position, ShadowDungeon game, int coins) {
        super(position, new Image("./res/basket.png"), game);
        this.coins = coins;
    }

    @Override
    public void uponHit(double damageRate) {
        // Upon 1 hit, basket is destroyed & coins are added
        getGame().getCurrentRoom().removeEntity(this);
        getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + coins);
    }
}
