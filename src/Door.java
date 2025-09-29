import bagel.Image;
import bagel.util.Point;

public class Door extends Obstacle{
    private final Image openDoorImage = new Image("res/unlocked_door.png");
    private final Image closedDoorImage = new Image("res/locked_door.png");
    private boolean isOpen;
    private final Room connectedRoom;
    private Door connectedRoomPlayerDoor;
    private final boolean isPrimary;

    public Door(Point doorPos, ShadowDungeon game, Room connectedRoom, boolean isPrimary) {

        // Position of this gameObject
        super(doorPos, new Image("res/locked_door.png"), game);
        this.connectedRoom = connectedRoom;
        this.isPrimary = isPrimary;

    }

    public boolean getIsPrimary() {
        return isPrimary;
    }

    public boolean getImageShownOpen(){
        return getImage() == openDoorImage;
    }

    // Which Door in the other room is this door connected to?
    public void setConnectedRoomPlayerDoor(Door connectedRoomPlayerDoor) {
        this.connectedRoomPlayerDoor = connectedRoomPlayerDoor;
    }

    public Door getConnectedRoomPlayerDoor() {
        return connectedRoomPlayerDoor;
    }

    public Room getConnectedRoom() {
        return connectedRoom;
    }

    protected void openDoor(){

        isOpen = true;
        setImage(this.openDoorImage);

    }

    protected void closeDoor(){

        isOpen = false;
        setImage(this.closedDoorImage);

    }

    public boolean getIsOpen(){
        return isOpen;
    }

    public boolean getOpenDoorShown(){
        return getImage() ==  openDoorImage;
    }

    public boolean getClosedDoorShown(){
        return getImage() ==  closedDoorImage;
    }

    // Set openDoor when a player just entered a room
    protected void setOpenDoorImage(){
        setImage(this.openDoorImage);
    }

    protected void shiftRoom(){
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

    // If the door is open, the player can touch & door is not an obstacle
    @Override
    public boolean collidesWith(Player player) {

        if(getImage() == closedDoorImage){
            return player.touches(this);
        }

        return false;
    }

    @Override
    public void update(){

        getImage().draw(getPos().x, getPos().y);

        // If playerSprite touches the door, then we try to shift the room.
        if(getGame().getPlayer().touches(this) && !getGame().getCurrentRoom().getJustEntered()){
            this.shiftRoom();
        }

    }

}
