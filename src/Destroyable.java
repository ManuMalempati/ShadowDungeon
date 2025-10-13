/** This interface makes entities destroyable which means they aren't rendered once destroyed.
 */
public interface Destroyable {
    /** This function runs required logic when the destroyable entity is hit by a missile based on damageRate
     * @param damageRate how much damage is the destroyable entity taking on this hit
     */
    void uponHit(double damageRate);
}
