import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

public class Store extends Entity{
    private final int healthPurchase;
    private final int weaponPurchase;

    public void setJustEntered(boolean justEntered) {
        this.justEntered = justEntered;
    }

    private boolean justEntered;

    public Store(Point entityPos, ShadowDungeon game, Image entitySprite) {
        super(entityPos, game, entitySprite);
        healthPurchase = getGame().getConfig().getPropInt("healthPurchase");
        weaponPurchase = getGame().getConfig().getPropInt("weaponPurchase");
    }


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

        // If player presses space, store is not displayed
//        if(input.wasPressed(Keys.valueOf("SPACE")) && !justEntered){
//            getGame().setStoreIsOpen(false);
//        }

        // Display image like any other entity
        super.update();
    }
}
