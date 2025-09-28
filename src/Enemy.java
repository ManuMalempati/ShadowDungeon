import bagel.Image;
import bagel.util.Point;

public class Enemy extends Combatant{
    private final double damageOnContact;

    public Enemy(Point entityPos, ShadowDungeon game, Image entitySprite, double damageOnContact, double health){
        super(entityPos, game, entitySprite, health);
        this.damageOnContact = damageOnContact;
    }

    public double getDamageOnContact() {
        return damageOnContact;
    }
}
