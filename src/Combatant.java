import bagel.Image;
import bagel.util.Point;

public abstract class Combatant extends Entity{
    private double health;

    public Combatant(Point entityPos, ShadowDungeon game, Image entitySprite, double health){
        super(entityPos, game, entitySprite);
        this.health = health;
    }

    public void setHealth(double health){
        this.health = health;
    }

    public double getHealth(){
        return this.health;
    }
}
