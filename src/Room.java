import bagel.Input;
import bagel.util.Point;
import java.util.ArrayList;
import java.util.List;

public abstract class Room {
    // We need to be able to access all game properties
    public ShadowDungeon game;
    private boolean justEntered;
    private boolean fullyUnlocked;
    private Door primaryDoor;
    private Door secondaryDoor;
    private final String label;
    private boolean lastEnteredDoorIsPrimary;
    private List<Entity> entities;
    private List<Entity> toAdd =  new ArrayList<>();
    private List<Entity> toRemove = new ArrayList<>();


    public List<Entity> getEntities() {
        return entities;
    }

    // Accept entities only or subclasses
    public void addEntities(List<? extends Entity> entities) {
        toAdd.addAll(entities);
    }

    public void addEntity(Entity entity) {
        toAdd.add(entity);
    }

    public  void removeEntity(Entity entity) {
        toRemove.add(entity);
    }

    public void removeAllEntities(List<? extends Entity> entities) {
        toRemove.addAll(entities);
    }

    public boolean getLastEnteredDoorIsPrimary() {
        return lastEnteredDoorIsPrimary;
    }

    public void setLastEnteredDoorIsPrimary(boolean lastEnteredDoorIsPrimary) {
        this.lastEnteredDoorIsPrimary = lastEnteredDoorIsPrimary;
    }

    public void setConnections() {

        // endRoom case
        if(this.secondaryDoor == null){
            getPrimaryDoor().setConnectedRoomPlayerDoor(getPrimaryDoor().getConnectedRoom().getSecondaryDoor());
        }
        // prepRoom case
        else if(this.primaryDoor == null){
            getSecondaryDoor().setConnectedRoomPlayerDoor(getSecondaryDoor().getConnectedRoom().getPrimaryDoor());
        }
        // battleRoom case
        else{
            // The primary door is always connected to the secondary door of the next room
            getPrimaryDoor().setConnectedRoomPlayerDoor(getPrimaryDoor().getConnectedRoom().getSecondaryDoor());
            // The secondary door is always connected to the primary door of the next room
            getSecondaryDoor().setConnectedRoomPlayerDoor(getSecondaryDoor().getConnectedRoom().getPrimaryDoor());
        }

    }

    public Room(ShadowDungeon game, String label) {
        this.game = game;
        this.justEntered = false;
        this.fullyUnlocked = false;
        this.label = label;
        this.entities = new ArrayList<>();
    }

    public String getLabel() {
        return label;
    }

    public Door getPrimaryDoor() {
        return primaryDoor;
    }

    public Door getSecondaryDoor() {
        return secondaryDoor;
    }

    protected void setPrimaryDoor(Door primaryDoor) {
        this.primaryDoor = primaryDoor;
    }

    protected void setSecondaryDoor(Door secondaryDoor) {
        this.secondaryDoor = secondaryDoor;
    }

    protected void setJustEntered(boolean justEntered){
        this.justEntered = justEntered;
    }

    public boolean getJustEntered(){
        return justEntered;
    }

    protected boolean getFullyUnlocked(){
        return this.fullyUnlocked;
    }

    protected void  setFullyUnlocked(boolean fullyUnlocked){
        this.fullyUnlocked = fullyUnlocked;
    }

    // Draws the doors and deals the scenario when player newly enters a room without Secondary door
    protected void updateDoors(Door primaryDoor){
        // If the player just entered the room, display an openDoor which is still locked
        if (getJustEntered()) {
            primaryDoor.setOpenDoorImage();
        }

        // If the player is not near the door anymore after in a new room, make sure it shows a closedDoor.
        if(!game.getPlayer().touches(primaryDoor)){
            if(!getFullyUnlocked()){
                primaryDoor.closeDoor();
            }
            else{
                primaryDoor.openDoor();
            }
            setJustEntered(false);
        }

        // Draw doors
        primaryDoor.update();

    }

    // Draws the doors and deals the scenario when player newly enters a room with secondary Door
    protected void updateDoors(Door primaryDoor, Door secondaryDoor){
        Door doorToBeHandled;
        if(lastEnteredDoorIsPrimary){
            doorToBeHandled = secondaryDoor;
        }
        else{
            doorToBeHandled = primaryDoor;
        }

        // If the player just entered the room, display an openDoor which is still locked
        if (getJustEntered()) {
            doorToBeHandled.setOpenDoorImage();
        }

        // If the player is not near the door anymore after in a new room, make sure it shows a closedDoor.
        if(!game.getPlayer().touches(doorToBeHandled)){
            if(!getFullyUnlocked()){

                // If this is a battleRoom, then now is the time to add all enemies.
                if(this instanceof BattleRoom battleRoom){
                    if(!battleRoom.getSpawnedEnemies()){
                        battleRoom.spawnEnemies();
                    }
                }

                primaryDoor.closeDoor();
                secondaryDoor.closeDoor();
            }
            else{
                primaryDoor.openDoor();
                secondaryDoor.openDoor();
            }
            setJustEntered(false);
        }

        // Draw doors
        primaryDoor.update();
        secondaryDoor.update();
    }

    // Check if any obstacle in the room is colliding with the given point
    public boolean collidesWithObstacle(Point pos){

        game.getPlayer().setPlayerPos(pos);

        for(Entity entity: entities){
            if(entity instanceof Obstacle obstacle){
                if(obstacle.collidesWith(game.getPlayer())){
                    game.getPlayer().setPlayerPos(game.getPlayer().getPreviousPlayerPos());
                    return true;
                }
            }
        }

        game.getPlayer().setPlayerPos(game.getPlayer().getPreviousPlayerPos());

        return false;
    }

    public abstract void setDoors();

    // Each Room must display different content
    public void update(Input input) {

        // We mark things that need to be added/deleted and removed and make changes to the list before loop starts
        // This is to avoid changes to the entities list whilst iterating through it.
        if (!toAdd.isEmpty()) {
            entities.addAll(toAdd);
            toAdd.clear();
        }
        if (!toRemove.isEmpty()) {
            entities.removeAll(toRemove);
            toRemove.clear();
        }

        // Make new BattleRoom Class later
        // Need to check if any enemies are present only in the battleRooms
        if(this instanceof BattleRoom && !justEntered){
            checkEnemies();
        }

        for (Entity entity : entities) {
            // If game is paused, just display the images. No movement/updates
            if(game.gameIsPaused()){
                entity.getImage().draw(entity.getPos().x,  entity.getPos().y);
            }

            // If game is not paused, update all entities as usual
            else{
                if (entity instanceof TreasureBox) {
                    ((TreasureBox) entity).update(input);
                } else if (entity instanceof KeyBulletKin) {
                    ((KeyBulletKin) entity).update(this);
                } else if (entity instanceof RestartArea){
                    ((RestartArea) entity).update(input);
                }
                else {
                    entity.update();
                }
            }
        }

    }

    public void checkEnemies(){
        // If no enemies left, then unlock doors.
        boolean enemyPresent = false;
        for (Entity entity : entities) {
            if (entity instanceof Enemy) {
                enemyPresent = true;
                break;
            }
        }
        if (!enemyPresent) {
            setFullyUnlocked(true);
            getPrimaryDoor().openDoor();
            getSecondaryDoor().openDoor();
        }
    }
}
