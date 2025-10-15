import bagel.Image;
import bagel.util.Point;

/** A basket is an obstacle that can be destroyed
 */
public class Basket extends Obstacle implements Destroyable{
    private final int coins;

    /** This function is used to instantiate Basket objects in the game that are obstacles and can be destroyed
     * @param coins third parameter of Basket, every baskets holds certain amount of coins defined in app.properties
     */
    public Basket(Point position, ShadowDungeon game, int coins) {
        super(position, new Image("./res/basket.png"), game);
        this.coins = coins;
    }

    /** This method destroys the basket and adds coins upon just 1 hit
     * @param damageRate how much damage the entity must take upon one bullet hit (however not useful for baskets)
     */
    @Override
    public void uponHit(double damageRate) {
        getGame().getCurrentRoom().removeEntity(this);
        getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + coins);
    }
}
