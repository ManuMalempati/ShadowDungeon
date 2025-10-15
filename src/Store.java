import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/** This class is used to have a Store object which is an Entity displayed on the screen to help buy upgrades and
 * health
 */
public class Store extends Entity{
    private final int healthPurchase;
    private final int weaponPurchase;

    /** This method is used to instantiate Store object which is an Entity displayed on the screen to help buy upgrades
     * and health
     * @param entityPos the position of the store to be displayed
     * @param game copy of game object
     * @param entitySprite image of the store to prompt user
     */
    public Store(Point entityPos, ShadowDungeon game, Image entitySprite) {
        super(entityPos, game, entitySprite);
        healthPurchase = getGame().getConfig().getPropInt("healthPurchase");
        weaponPurchase = getGame().getConfig().getPropInt("weaponPurchase");
    }

    /** This method is used to update the weapon level or the health based on the input of the user
     * @param input Input object to track which key the user pressed
     */
    public void update(Input input) {

        // Health Upgrade
        if(input.wasPressed(Keys.valueOf("E"))){
            // Only if enough coins available and max weaponLevel not reached
            if(getGame().getPlayer().getCoins() >= healthPurchase){

                // Add health bonus
                getGame().getPlayer().setHealth(getGame().getPlayer().getHealth() + getGame().getConfig().getPropInt("healthBonus"));

                // Deduct coins
                getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() - healthPurchase);
            }
        }

        // Weapon Upgrade
        if(input.wasPressed(Keys.valueOf("L"))){
            // Only if enough coins available and max weaponLevel not reached
            if(getGame().getPlayer().getCoins() >= weaponPurchase && getGame().getPlayer().getWeaponLevel() < 2){

                // Add one weaponLevel
                getGame().getPlayer().setWeaponLevel(getGame().getPlayer().getWeaponLevel() + 1);

                // Deduct coins
                getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() - weaponPurchase);
            }
        }

        // If player pressed P, restart game
        if(input.wasPressed(Keys.valueOf("P"))){
            getGame().restartGame();
        }

        // Display image like any other entity
        super.update();
    }
}
