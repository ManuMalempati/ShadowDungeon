import bagel.Image;
import bagel.util.Point;

/** Combatant is an entity that has health
 */
public abstract class Combatant extends Entity{
    private double health;

    /** This function is used to help instantiate a combatant which has health
     * @param entityPos position of the combatant
     * @param game copy of game object
     * @param entitySprite image of combatant
     * @param health starting health of the combatant
     */
    public Combatant(Point entityPos, ShadowDungeon game, Image entitySprite, double health){
        super(entityPos, game, entitySprite);
        this.health = health;
    }

    /** This method removes entity so that it is not rendered anymore if health falls to zero
     * @param health health level to set
     */
    public void setHealth(double health){

        this.health = health;

        // If combatant is out of health, no need to render anymore
        if(getHealth() <= 0){
            getGame().getCurrentRoom().removeEntity(this);
        }
    }

    /** This method returns the current health of entity
     * @return double returns the current health of entity
     */
    public double getHealth(){
        return this.health;
    }
}
