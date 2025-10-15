import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/** The main parent class used to set up and run a shadowDungeon game instance
 */
public class ShadowDungeon extends AbstractGame {
    private final GameConfig config;
    private final Image background;
    private final double width;
    private final double height;
    private PrepRoom prepRoom;
    private BattleRoomA battleRoomA;
    private BattleRoomB battleRoomB;
    private EndRoom endRoom;
    private Room currentRoom;
    private Player player;
    private final Font playerStatsFont;
    private List<Room> Rooms;
    private Store store;
    private boolean storeIsOpen;

    /** Method used to check if the game is paused or not
     * @return boolean returns true if the game is paused, false otherwise
     */
    public boolean gameIsPaused() {
        return storeIsOpen;
    }

    /** Method used to get a list of all the rooms in the game
     * @return List<Room> this returns a list of all the rooms present in the game
     */
    public List<Room> getRooms() {
        return Rooms;
    }

    /** This method is used to get the config object of the game to access all the helper methods
     * @return GameConfig returns the config object of the game to access all the helper methods
     */
    public GameConfig getConfig(){
        return config;
    }

    /** This method is used to get the player object in the game
     * @return Player returns the player object in the game
     */
    public Player getPlayer(){
        return player;
    }

    /** This method is used to update the current room and place the player in the given position
     * @param currentRoom the new room
     * @param pos the point at which the player should be placed in the new room
     */
    public void setCurrentRoom(Room currentRoom, Point pos) {
        this.currentRoom = currentRoom;
        player.setPlayerPos(pos);
    }

    /** This method is used to get the current room
     * @return Room returns the object of current room
     */
    public Room getCurrentRoom(){
        return currentRoom;
    }

    /** This room is used to get the end room
     * @return Room returns the endRoom object
     */
    public EndRoom getEndRoom(){
        return endRoom;
    }

    /** This method is used to restart the game by resetting necessary instance variables, setting up new rooms,
     * store and resetting other states.
     */
    public void restartGame(){
        // New entity & rooms
        this.player= new Player(this);
        this.prepRoom = new PrepRoom(this, "prep");
        this.battleRoomA = new BattleRoomA(this, "A");
        this.battleRoomB = new BattleRoomB(this, "B");
        this.endRoom = new EndRoom(this, "end");

        // Add all the rooms to a list.
        Rooms = new ArrayList<>();
        Rooms.add(prepRoom);
        Rooms.add(battleRoomA);
        Rooms.add(battleRoomB);
        Rooms.add(endRoom);

        // Set all the doors for each room
        for (Room room : Rooms) {
            room.setDoors();
        }

        // After we set doors, we link them
        for (Room room : Rooms) {
            room.setConnections();
        }

        // Update state of current room
        this.currentRoom = prepRoom;

        this.store = new Store(config.getPropCoord("store"), this, new Image("res/store.png"));
        this.storeIsOpen = false;
    }

    /** Used to create a game instance with given properties
     * @param gameProps Properties object that contains data from the app.properties file
     * @param messageProps Properties object that contains data from the message.properties file
     */
    public ShadowDungeon(Properties gameProps, Properties messageProps) {
        super(Integer.parseInt(gameProps.getProperty("window.width")),
                Integer.parseInt(gameProps.getProperty("window.height")),
                messageProps.getProperty("title"));

        // Setup helper class for accessing props
        this.config = new GameConfig(gameProps,  messageProps, this);

        // Setup environment
        this.width = config.getPropInt("window.width");
        this.height = config.getPropInt("window.height");
        this.background = new Image("res/background.png");

        // Gathering different fonts needed through config helper class
        this.playerStatsFont = config.getFont("playerStats.fontSize");

        // New entity & rooms
        this.player= new Player(this);
        this.prepRoom = new PrepRoom(this, "prep");
        this.battleRoomA = new BattleRoomA(this, "A");
        this.battleRoomB = new BattleRoomB(this, "B");
        this.endRoom = new EndRoom(this, "end");

        // Add all the rooms to a list.
        Rooms = new ArrayList<>();
        Rooms.add(prepRoom);
        Rooms.add(battleRoomA);
        Rooms.add(battleRoomB);
        Rooms.add(endRoom);

        // Set all the doors for each room by linking them to one another
        for (Room room : Rooms) {
            room.setDoors();
        }

        for (Room room : Rooms) {
            room.setConnections();
        }

        // Update state of current room
        this.currentRoom = prepRoom;

        // Setup store
        this.store = new Store(config.getPropCoord("store"), this, new Image("res/store.png"));
    }


    /**
     * Render the relevant screen based on the keyboard input given by the user and the status of the gameplay.
     * @param input The current mouse/keyboard input.
     */
    @Override
    public void update(Input input) {

        // default behaviour
        if (input.wasPressed(Keys.ESCAPE)) {
            Window.close();
        }

        // Layer 1
        // Background always displayed
        background.draw(width/2, height/2);

        // Layer 2
        // Display items based on current room
        currentRoom.update(input);

        // Layer 3
        // Draw player sprite
        if(gameIsPaused()){
            player.getImage().draw(player.getPos().x, player.getPos().y);
        }
        else{
            player.update(input);
        }

        // Layer 4
        // Player stats always displayed
        playerStatsFont.drawString(config.getMessageProp("coinDisplay") + " " + this.player.getCoins(), config.getPropCoord("coinStat").x, config.getPropCoord("coinStat").y);
        playerStatsFont.drawString(config.getMessageProp("healthDisplay") + " " + String.format("%.1f", getPlayer().getHealth()), config.getPropCoord("healthStat").x, config.getPropCoord("healthStat").y);
        playerStatsFont.drawString(config.getMessageProp("weaponDisplay") + " " + this.player.getWeaponLevel(), config.getPropCoord("weaponStat").x, config.getPropCoord("weaponStat").y);
        playerStatsFont.drawString(config.getMessageProp("keyDisplay") + " " + this.player.getKeyCount(), config.getPropCoord("keyStat").x, config.getPropCoord("keyStat").y);

        // Layer 5
        // Store displayed only when SpaceBar is pressed
        if(storeIsOpen && input.wasPressed(Keys.valueOf("SPACE"))){
            storeIsOpen = false;
        } else if (!storeIsOpen && input.wasPressed(Keys.valueOf("SPACE"))) {
            storeIsOpen = true;
        }

        if(storeIsOpen){
            store.update(input);
        }
    }


    /**
     * The main entry point of the Shadow Dungeon game.
     *
     * This method loads the game properties and message files, initializes the game,
     * and starts the game loop.
     *
     * @param args Command-line arguments (not used in this game).
     */
    public static void main(String[] args) {
        Properties gameProps = IOUtils.readPropertiesFile("res/app.properties");
        Properties messageProps = IOUtils.readPropertiesFile("res/message.properties");
        ShadowDungeon game = new ShadowDungeon(gameProps, messageProps);
        game.run();
    }
}
