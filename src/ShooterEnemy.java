import bagel.Image;
import bagel.util.Point;

/** This class is used to instantiate a ShooterEnemy which is an enemy that can shoot at the player
 * and can be destroyed by the player, giving coins.
 */
public class ShooterEnemy extends Enemy implements Shootable,Destroyable{
    private final double shootFrequency;
    private int framesSinceLastShot;
    private final int coins;

    /** This method is used to instantiate a ShooterEnemy which shoots based on shootFrequency and has coins that the
     * player can gain if they kill this ShooterEnemy.
     * @param entityPos the position of the shooterEnemy
     * @param game a copy of the game object
     * @param entitySprite the image of the shooterEnemy
     * @param health the starting health of the shooterEnemy
     * @param shootFrequency a fireball will be shot at player every x frames specified by shootFrequency
     * @param coins the amount of coins the player gains once they kill this ShooterEnemy
     */
    public ShooterEnemy(Point entityPos, ShadowDungeon game, Image entitySprite, double health, double shootFrequency, int coins) {
        super(entityPos, game, entitySprite, health);
        this.shootFrequency = shootFrequency;
        this.coins = coins;
    }

    /** This method is used to spawn fireballs aimed at the player
     * @param damageRate the damage dealt when missile is in contact with a relevant combatant
     * @param speed the speed at which the missile must move towards the target
     * @param target the target which the missile must move towards
     */
    @Override
    public void shoot(double damageRate, double speed, Point target) {
        Missile bullet = new Missile(
                getPos(),
                getGame(),
                getGame().getConfig().getPropDouble("fireballSpeed"),
                getGame().getConfig().getPropDouble("fireballDamage"),
                "fireball", new Image("./res/fireball.png"),
                target);
        getGame().getCurrentRoom().addEntity(bullet);
    }

    /** This method is used to ensure the fireballs are shoot at the right frequency, update and render the ShooterEnemy
     */
    @Override
    public void update() {
        framesSinceLastShot += 1;

        /* Don't start shooting until player is not touching door anymore */
        if(!getGame().getCurrentRoom().getJustEntered()){
            if(framesSinceLastShot == shootFrequency){
                // Shoot at player
                shoot(getDamageOnContact(), shootFrequency, getGame().getPlayer().getPos());
                framesSinceLastShot = 0;
            }
        }

        super.update();
    }

    /** This method should be called when a bullet hits the ShooterEnemy. It will reduce health of ShooterEnemy, remove
     * the ShooterEnemy if health falls below zero and gives coins to player
     * @param damageRate how much damage is the destroyable entity taking on this hit
     */
    @Override
    public void uponHit(double damageRate) {
        setHealth(getHealth() - damageRate);
        if(getHealth() <= 0){
            getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + coins);

            // 5 extra coins for robot
            if(getGame().getPlayer().getPlayerType().equals("robot")){
                getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + 5);
            }
        }
    }

}
