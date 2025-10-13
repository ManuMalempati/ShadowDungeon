import bagel.Image;
import bagel.util.Point;

/** Door class instantiates a door object with an image and all connection logic and which can also act as an Obstacle
 */
public class Door extends Obstacle{
    private final Image openDoorImage = new Image("res/unlocked_door.png");
    private final Image closedDoorImage = new Image("res/locked_door.png");
    private boolean isOpen;
    private final Room connectedRoom;
    private Door connectedRoomPlayerDoor;
    private final boolean isPrimary;

    /** This function creates a new door by initialising with values from following parameters
     * @param doorPos position of the door in the room
     * @param game copy of game object
     * @param connectedRoom object of room to which the door is connected to
     * @param isPrimary label for the door to identify if its primary or secondary
     */
    public Door(Point doorPos, ShadowDungeon game, Room connectedRoom, boolean isPrimary) {

        // Position of this gameObject
        super(doorPos, new Image("res/locked_door.png"), game);
        this.connectedRoom = connectedRoom;
        this.isPrimary = isPrimary;

    }

    /** This function is used to check if the door is primary or secondary
     * @return boolean this returns whether this is primary or secondary door
     */
    public boolean getIsPrimary() {
        return isPrimary;
    }

    /** This function is used to check if the door is being displayed as open or not
     * @return boolean this returns whether the door is being displayed as open or not
     */
    public boolean getImageShownOpen(){
        return getImage() == openDoorImage;
    }

    /** This function sets which door in the other room that this door is connected to
     * @param connectedRoomPlayerDoor the door in the other room that the player must spawn at when they touch this door
     */
    public void setConnectedRoomPlayerDoor(Door connectedRoomPlayerDoor) {
        this.connectedRoomPlayerDoor = connectedRoomPlayerDoor;
    }

    /** This function returns which door in the other room that this door is connected to
     * @return Door This returns the door in the other room that this door is connected to
     */
    public Door getConnectedRoomPlayerDoor() {
        return connectedRoomPlayerDoor;
    }

    /** This function returns which room that this door is connected to
     * @return Room This returns the room that this door is connected to
     */
    public Room getConnectedRoom() {
        return connectedRoom;
    }

    /** This function sets the door's isOpen to true and makes it display an open door
     */
    public void openDoor(){
        isOpen = true;
        setImage(this.openDoorImage);
    }

    /** This function sets the door's isOpen to false and makes it display a closed door
     */
    public void closeDoor(){
        isOpen = false;
        setImage(this.closedDoorImage);
    }

    /** This function displays the door as open but keeps the door's isOpen status same
     */
    public void setOpenDoorImage(){
        setImage(this.openDoorImage);
    }

    /** This function updates the current room to the new room, handles room entry logic and keeps all doors unlocked
     * if the next room is the end room.
     */
    public void shiftRoom(){
        if (this.isOpen){

            // We specify that we just entered next room
            connectedRoom.setJustEntered(true);
            connectedRoom.setLastEnteredDoorIsPrimary(this.isPrimary);

            // If the next room is the endRoom, we know we finished the game successfully
            if(connectedRoom == getGame().getEndRoom()){
                // Set all the doors open
                getGame().getEndRoom().setFullyUnlocked(true);
            }

            // Change current room
            getGame().setCurrentRoom(connectedRoom, getConnectedRoomPlayerDoor().getPos());

        }
    }

    /** This function is used to check whether player is colliding with the door when it is closed
     * @param player player object
     * @return boolean this returns whether player is colliding with the door or not (when it is closed)
     */
    // If the door is open, the player can touch & door is not an obstacle
    @Override
    public boolean collidesWith(Player player) {

        if(getImage() == closedDoorImage){
            return player.touches(this);
        }

        return false;
    }

    /** This function renders the door image and shifts room if the player collides with the door when it is closed
     */
    @Override
    public void update(){

        getImage().draw(getPos().x, getPos().y);

        // If playerSprite touches the door, then we try to shift the room.
        if(getGame().getPlayer().touches(this) && !getGame().getCurrentRoom().getJustEntered()){
            this.shiftRoom();
        }

    }

}
