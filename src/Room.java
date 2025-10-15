import bagel.Input;
import bagel.util.Point;
import java.util.ArrayList;
import java.util.List;

/** This class is used to instantiate rooms containing entities and other functionality
 */
public abstract class Room {
    /** game contents need to be accessed by many other classes
     */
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


    /** method to get a list of all the current entities within the room
     * @return List<Entity> returns a list of all current entities within the room
     */
    public List<Entity> getEntities() {
        return entities;
    }

    /** This method is used to add new entities to the current entity list of the room
     * @param entities the list of new entities (or subclasses of entities) that need to be added to the entities list
     */
    public void addEntities(List<? extends Entity> entities) {
        toAdd.addAll(entities);
    }

    /** This method is used to add a single entity to the entity list
     * @param entity the new entity that needs to be added
     */
    public void addEntity(Entity entity) {
        toAdd.add(entity);
    }

    /** This method is used to remove a single entity from the entities list
     * @param entity the entity to be removed
     */
    public  void removeEntity(Entity entity) {
        toRemove.add(entity);
    }

    /** This method is used to remove a list of entities from the current entities list
     * @param entities the list of entities to be removed
     */
    public void removeAllEntities(List<? extends Entity> entities) {
        toRemove.addAll(entities);
    }

    /** This method is used to check whether the door from which the player entered this room is primary
     * @return boolean this returns whether the door from which the player entered this room is primary or not
     */
    public boolean getLastEnteredDoorIsPrimary() {
        return lastEnteredDoorIsPrimary;
    }

    /** This method is used to set whether the door from which the player entered this room is primary
     * @param lastEnteredDoorIsPrimary whether the door from which the player entered this room is primary
     */
    public void setLastEnteredDoorIsPrimary(boolean lastEnteredDoorIsPrimary) {
        this.lastEnteredDoorIsPrimary = lastEnteredDoorIsPrimary;
    }

    /** This method is used to establish the door connections from this room to other rooms
     */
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

    /** This method is used to help instantiate a Room with specified properties
     * @param game copy of the game object
     * @param label a string to identify which type of room this is (e.g. battleRoom A or prepRoom)
     */
    public Room(ShadowDungeon game, String label) {
        this.game = game;
        this.justEntered = false;
        this.fullyUnlocked = false;
        this.label = label;
        this.entities = new ArrayList<>();
    }

    /** Method to get what type of room this is
     * @return String this returns what type of room this is
     */
    public String getLabel() {
        return label;
    }

    /** This method is used to get the primary door of the room
     * @return Door this returns the primary door of the room
     */
    public Door getPrimaryDoor() {
        return primaryDoor;
    }

    /** This method is used to get the secondary door of the room
     * @return Door this returns the secondary door of the room
     */
    public Door getSecondaryDoor() {
        return secondaryDoor;
    }

    /** This method is used to set the primary door of the room
     * @param primaryDoor this sets the primary door of the room
     */
    public void setPrimaryDoor(Door primaryDoor) {
        this.primaryDoor = primaryDoor;
    }

    /** This method is used to set the secondary door of the room
     * @param secondaryDoor this sets the secondary door of the room
     */
    public void setSecondaryDoor(Door secondaryDoor) {
        this.secondaryDoor = secondaryDoor;
    }

    /** This method is used to set if the player just entered the room
     * @param justEntered a boolean stating if the player just entered the room
     */
    public void setJustEntered(boolean justEntered){
        this.justEntered = justEntered;
    }

    /** This method is used to check if the player just entered the room
     * @return boolean returns if the player just entered the room or not
     */
    public boolean getJustEntered(){
        return justEntered;
    }

    /** This method is used to check if the room is fully unlocked or not
     * @return boolean this returns if the room is fully unlocked or not
     */
    public boolean getFullyUnlocked(){
        return this.fullyUnlocked;
    }

    /** This method is used to set if the room is fully unlocked or not
     * @param fullyUnlocked boolean to set if the room is fully unlocked or not
     */
    public void  setFullyUnlocked(boolean fullyUnlocked){
        this.fullyUnlocked = fullyUnlocked;
    }

    /** This method draws the doors and deals the scenario when player newly enters a room without Secondary door
     * @param primaryDoor the primary door of the room
     */
    public void updateDoors(Door primaryDoor){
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

    /** This method draws the doors and deals the scenario when player newly enters a room with Secondary door
     * @param primaryDoor the primary door of the room
     * @param secondaryDoor the secondary door of the room
     */
    public void updateDoors(Door primaryDoor, Door secondaryDoor){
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

    /** This method checks if any obstacle in the room is colliding with the given point
     * @param pos the point to be checked for collision
     * @return boolean returns true if any obstacle in the room is colliding with the given point
     */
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

    /** This method is used to initialise all the doors in the room and set their connections
     */
    public abstract void setDoors();

    /** This method is used render & update all entities in the room
     * @param input input object to track the input of the user
     */
    public void update(Input input) {

        /* We mark things that need to be added/deleted and removed and make changes to the list before loop starts
           This is to avoid changes to the entities list whilst iterating through it. */
        if (!toAdd.isEmpty()) {
            entities.addAll(toAdd);
            toAdd.clear();
        }
        if (!toRemove.isEmpty()) {
            entities.removeAll(toRemove);
            toRemove.clear();
        }

        /* Need to check if any enemies are present only in the battleRooms */
        if(this instanceof BattleRoom && !justEntered){
            checkEnemies();
        }

        for (Entity entity : entities) {
            /* If game is paused, just display the images. No movement/updates */
            if(game.gameIsPaused()){
                entity.getImage().draw(entity.getPos().x,  entity.getPos().y);
            }

            /* If game is not paused, update all entities as usual */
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

    /** This method is used to unlock doors if no enemies are present
     */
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
