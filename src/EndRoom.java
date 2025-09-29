import bagel.Font;
import bagel.Image;
import bagel.Input;

public class EndRoom extends Room{
    private final Font endMsgFont;
    private final RestartArea restartArea;

    public EndRoom(ShadowDungeon game, String label) {

        super(game, label);

        endMsgFont = game.getConfig().getFont("title.fontSize");

        restartArea = new RestartArea(game.getConfig().getPropCoord("restartarea.end"), new Image("res/restart_area.png"), game);

        super.addEntity(restartArea);
    }

    // Set a function to be called, door can be initialised only after battleRoomA has been initialised.
    public void setDoors (){

        // For prepRoom, the door should act as a primary room, leading back to a secondary room
        setPrimaryDoor(new Door(game.getConfig().getPropCoord("door.end"), game, game.getConfig().getPropConnectedRoom("door.end"), true));

        addEntity(getPrimaryDoor());
    }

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
