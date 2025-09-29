import bagel.*;
import bagel.util.Point;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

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

    public boolean gameIsPaused() {
        return storeIsOpen;
    }

    public List<Room> getRooms() {
        return Rooms;
    }

    public GameConfig getConfig(){
        return config;
    }

    public Player getPlayer(){
        return player;
    }

    public void setCurrentRoom(Room currentRoom, Point pos) {
        this.currentRoom = currentRoom;
        player.setPlayerPos(pos);
    }

    public Room getCurrentRoom(){
        return currentRoom;
    }

    public BattleRoomA getBattleRoomA(){
        return battleRoomA;
    }

    public BattleRoomB getBattleRoomB(){
        return battleRoomB;
    }

    public PrepRoom getPrepRoom(){
        return prepRoom;
    }

    public EndRoom getEndRoom(){
        return endRoom;
    }

    protected void restartGame(){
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
    protected void update(Input input) {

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
            store.setJustEntered(true);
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
