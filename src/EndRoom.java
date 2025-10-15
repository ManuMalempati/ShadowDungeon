import bagel.Font;
import bagel.Image;
import bagel.Input;

/** The EndRoom class is a type of Room that has special entities and contents
 */
public class EndRoom extends Room{
    private final Font endMsgFont;
    private final RestartArea restartArea;

    /** This method is used to instantiate an EndRoom with required entities and messages
     * @param game copy of game object
     * @param label to identify the type of room
     */
    public EndRoom(ShadowDungeon game, String label) {

        super(game, label);

        endMsgFont = game.getConfig().getFont("title.fontSize");

        restartArea = new RestartArea(game.getConfig().getPropCoord("restartarea.end"), new Image("res/restart_area.png"), game);

        super.addEntity(restartArea);
    }

    /** This method is used to initialise doors since doors can be initialised once the room has been created
     */
    public void setDoors (){

        // For prepRoom, the door should act as a primary room, leading back to a secondary room
        setPrimaryDoor(new Door(game.getConfig().getPropCoord("door.end"), game, game.getConfig().getPropConnectedRoom("door.end"), true));

        addEntity(getPrimaryDoor());
    }

    /** This method renders & updates all the entities, titles within the room
     * @param input input object to track the input of the user
     */
    @Override
    public void update(Input input) {
        // Draw and update doors.
        updateDoors(getPrimaryDoor());

        // Dynamically update message
        String message;
        if (getFullyUnlocked()) {
            message = game.getConfig().getMessageProp("gameEnd.won");
        } else {
            message = game.getConfig().getMessageProp("gameEnd.lost");
        }

        // Get End Message X position dynamically based on the type of message
        double endMsgX = ((double) game.getConfig().getPropInt("window.width") / 2) - endMsgFont.getWidth(message) / 2;

        endMsgFont.drawString(message, endMsgX, game.getConfig().getPropInt("title.y"));

        // update all entities
        super.update(input);

        // Unlock door
        if(getFullyUnlocked()){
            getPrimaryDoor().openDoor();
        }

    }
}
