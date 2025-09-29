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

        // If combatant is out of health, no need to render anymore
        if(getHealth() <= 0){
            // If this is a KeyBulletKin, drop key before dying
            if(this instanceof KeyBulletKin){
                getGame().getCurrentRoom().addEntity(new Key(getPos(), getGame()));
            }
            getGame().getCurrentRoom().removeEntity(this);
        }
    }

    public double getHealth(){
        return this.health;
    }
}
