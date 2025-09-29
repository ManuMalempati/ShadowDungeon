import bagel.Image;
import bagel.util.Point;

public class Enemy extends Combatant{
    private final double damageOnContact;

    public Enemy(Point entityPos, ShadowDungeon game, Image entitySprite, double health){
        super(entityPos, game, entitySprite, health);
        this.damageOnContact = game.getConfig().getPropDouble("riverDamagePerFrame");
    }

    public double getDamageOnContact() {
        return damageOnContact;
    }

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
