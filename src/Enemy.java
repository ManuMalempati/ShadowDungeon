import bagel.Image;
import bagel.util.Point;

/** This class is used to initiate enemies that are combatants, impacting player health on contact
 */
public class Enemy extends Combatant{
    private final double damageOnContact;

    /** This method is used to instantiate an Enemy with the required properties
     * @param entityPos position of the enemy (initial position for KeyBulletKin)
     * @param game copy of game object
     * @param entitySprite image of enemy to be displayed
     * @param health initial health of the enemy
     */
    public Enemy(Point entityPos, ShadowDungeon game, Image entitySprite, double health){
        super(entityPos, game, entitySprite, health);
        this.damageOnContact = game.getConfig().getPropDouble("riverDamagePerFrame");
    }

    /** This method tells how much damage is done to the player upon contact
     * @return double this returns how much damage is done to the player upon contact
     */
    public double getDamageOnContact() {
        return damageOnContact;
    }

    /** This method renders, updates enemy once player doesn't touch the door anymore the first time and updates
     * player health if player touches this enemy.
     */
    public void update(){

        // If playerSprite touches the enemy, then we reduce health.
        if(getGame().getPlayer().touches(this)){
            getGame().getPlayer().setHealth(getGame().getPlayer().getHealth() - damageOnContact);
        }

        // Only display enemies when the player is not touching door anymore the first time
        if(!getGame().getCurrentRoom().getJustEntered()){
            super.update();
        }

    }
}
