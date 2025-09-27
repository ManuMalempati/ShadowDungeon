import bagel.Image;
import bagel.util.Point;

public abstract class Combatant extends Entity{
    private double health;
    private final ShadowDungeon game;

    public Combatant(Point entityPos, ShadowDungeon game, Image entitySprite, double health){
        super(entityPos, game, entitySprite);
        this.game = game;
        this.health = health;
    }

    public void setHealth(double health){
        this.health = health;
    }

    public double getHealth(){
        return this.health;
    }
}
