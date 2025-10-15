import bagel.Font;
import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;

/** This class is a type of room that has special titles, restart area, one door and other functionality
 */
public class PrepRoom extends Room {
    private final Font titleFont;
    private final double titleXPos;
    private final Font promptFont;
    private final double promptXPos;
    private final double selectXPos;
    private final Font playerStatsFont;
    private final RestartArea restartArea;
    private final GameConfig config = game.getConfig();

    /** This method is used to instantiate a prep room with required entities and properties given
     * @param game a copy of the game object
     * @param label a string to identify what type of room this is
     */
    public PrepRoom(ShadowDungeon game, String label) {
        super(game, label);

        titleFont = game.getConfig().getFont("title.fontSize");
        promptFont = game.getConfig().getFont("prompt.fontSize");
        playerStatsFont = game.getConfig().getFont("playerStats.fontSize");

        restartArea = new RestartArea(game.getConfig().getPropCoord("restartarea.prep"),
                new Image("res/restart_area.png"), game);
        super.addEntity(restartArea);

        double windowWidth = game.getConfig().getPropInt("window.width");
        titleXPos = (windowWidth/2) - titleFont.getWidth(game.getConfig().getMessageProp("title"))/2;
        promptXPos = (windowWidth/2) - promptFont.getWidth(game.getConfig().getMessageProp("moveMessage"))/2;
        selectXPos = (windowWidth/2) - promptFont.getWidth(game.getConfig().getMessageProp("selectMessage"))/2;
    }

    /** A method to set the door which can be called to initialise the door only after prepRoom is initialised
     */
    public void setDoors (){

        // The PrepRoom Door must act as both a primary and secondary door(enter into and enter out of)
        Door door = new Door(config.getPropCoord("door.prep"), game,
                config.getPropConnectedRoom("door.prep"), false);
        setSecondaryDoor(door);
        setPrimaryDoor(door);

        // Add all entities to the entityList
        addEntity(getPrimaryDoor());

    }

    /** This method is used to render, update all entities, draw content and unlock door if r or m is pressed
     * @param input input object to track the input of the user
     */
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

        // Points are given for stats, descriptions and end message
        // Use playerStatsFont for all of this
        Point marineMessagePoint = config.getPropCoord("marineMessage");
        playerStatsFont.drawString(config.getMessageProp("marineDescription"), marineMessagePoint.x, marineMessagePoint.y);

        Point robotMessagePoint = config.getPropCoord("robotMessage");
        playerStatsFont.drawString(config.getMessageProp("robotDescription"), robotMessagePoint.x, robotMessagePoint.y);

        // Images
        Image robotImage = new Image("res/robot_sprite.png");
        robotImage.draw(config.getPropCoord("Robot").x, config.getPropCoord("Robot").y);

        Image marineImage = new Image("res/marine_sprite.png");
        marineImage.draw(config.getPropCoord("Marine").x, config.getPropCoord("Marine").y);

        // Update all entities in the room.
        super.update(input);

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
