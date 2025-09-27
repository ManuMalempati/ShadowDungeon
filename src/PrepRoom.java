import bagel.Font;
import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

public class PrepRoom extends Room {
    private final Font titleFont;
    private final double titleXPos;
    private final Font promptFont;
    private final double promptXPos;
    private final double selectXPos;
    private final RestartArea restartArea;
    private final GameConfig config = game.getConfig();

    public PrepRoom(ShadowDungeon game, String label) {

        super(game, label);

        titleFont = game.getConfig().getFont("title.fontSize");
        promptFont = game.getConfig().getFont("prompt.fontSize");

        restartArea = new RestartArea(game.getConfig().getPropCoord("restartarea.prep"),
                new Image("res/restart_area.png"), game);

        double windowWidth = game.getConfig().getPropInt("window.width");
        titleXPos = (windowWidth/2) - titleFont.getWidth(game.getConfig().getMessageProp("title"))/2;
        promptXPos = (windowWidth/2) - promptFont.getWidth(game.getConfig().getMessageProp("moveMessage"))/2;
        selectXPos = (windowWidth/2) - promptFont.getWidth(game.getConfig().getMessageProp("selectMessage"))/2;
    }

    // Set a function to be called, door can be initialised only after battleRoomA has been initialised.
    public void setDoors (){

        // The PrepRoom Door must act as both a primary and secondary door(enter into and enter out of)
        Door door = new Door(config.getPropCoord("door.prep"), game,
                config.getPropConnectedRoom("door.prep"), false);
        setSecondaryDoor(door);
        setPrimaryDoor(door);

        // Add all obstacles to a list.
        addEntity(getPrimaryDoor());

    }

    @Override
    public void update(Input input) {

        // Draw and update doors.
        updateDoors(getPrimaryDoor());

        // title
        titleFont.drawString(config.getMessageProp("title"), titleXPos,
                config.getPropInt("title.y"));

        // prompting messages
        promptFont.drawString(config.getMessageProp("moveMessage"), promptXPos,
                config.getPropInt("moveMessage.y"));

        promptFont.drawString(config.getMessageProp("selectMessage"), selectXPos,
                config.getPropInt("selectMessage.y"));

        Point marineMessagePoint = config.getPropCoord("marineMessage");
        promptFont.drawString(config.getMessageProp("marineDescription"), marineMessagePoint.x, marineMessagePoint.y);

        Point robotMessagePoint = config.getPropCoord("robotMessage");
        promptFont.drawString(config.getMessageProp("robotDescription"), robotMessagePoint.x, robotMessagePoint.y);

        restartArea.update(input);

        // Unlock door if r or m is pressed and set corresponding character
        if(input.wasPressed(Keys.valueOf("R"))){
            game.getPlayer().setPlayerType("robot");
            getPrimaryDoor().openDoor();
            setFullyUnlocked(true);
        } else if (input.wasPressed(Keys.valueOf("M"))) {
            game.getPlayer().setPlayerType("marine");
            getPrimaryDoor().openDoor();
            setFullyUnlocked(true);
        }

    }
}
