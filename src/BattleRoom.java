public abstract class BattleRoom extends Room {
    private boolean spawnedEnemies = false;

    public BattleRoom(ShadowDungeon game, String label) {
        super(game, label);
    }

    public abstract void spawnEnemies();

    public void setSpawnedEnemies(boolean spawnedEnemies) {
        this.spawnedEnemies = spawnedEnemies;
    }

    public boolean getSpawnedEnemies() {
        return spawnedEnemies;
    }
}
