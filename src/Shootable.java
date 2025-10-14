import bagel.util.Point;

/** This interface can be applied to any entity that needs to shoot missiles
 */
public interface Shootable {
    /** This method is used to launch missile towards a specified target, at a given speed and deals damage to the
     * combatant when in contact with the missile according to damageRate.
     * @param damageRate the damage dealt when missile is in contact with a relevant combatant
     * @param speed the speed at which the missile must move towards the target
     * @param target the target which the missile must move towards
     */
    void shoot(double damageRate, double speed, Point target);
}
