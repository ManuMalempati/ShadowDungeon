/** BattleRoom is a type of Room that has enemies
 */
public abstract class BattleRoom extends Room {
    private boolean spawnedEnemies = false;

    /**
     * @param game a copy of game object
     * @param label to help identify which battleRoom (A or B)
     */
    public BattleRoom(ShadowDungeon game, String label) {
        super(game, label);
    }

    /** A function to spawn all enemies
     */
    public abstract void spawnEnemies();

    /** This function marks if the BattleRoom has spawned the enemies already or not
     * @param spawnedEnemies this is set to true if enemies have been displayed
     */
    public void setSpawnedEnemies(boolean spawnedEnemies) {
        this.spawnedEnemies = spawnedEnemies;
    }

    /** This function is used to check whether enemies have already been spawned or not.
     * @return boolean this returns whether enemies have already been spawned or not.
     */
    public boolean getSpawnedEnemies() {
        return spawnedEnemies;
    }
}
