import bagel.Font;
import bagel.Image;
import bagel.util.Point;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Properties;

/** This class contains helper methods that are used to retrieve properties easily
 */
public class GameConfig {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private final ShadowDungeon game;

    /** This method is used to instantiate a GameConfig object, providing helper methods that can be used
     * @param gameProps game properties
     * @param messageProps message properties
     * @param game copy of game
     */
    public GameConfig(Properties gameProps, Properties messageProps, ShadowDungeon game) {

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;
        this.game = game;

    }

    /** This method is used return an integer given a property name
     * @param propName name of property
     * @return int the integer associated with the propName in game props
     */
    public int getPropInt(String propName) {
        return Integer.parseInt(GAME_PROPS.getProperty(propName));
    }

    /** This method is used return a double given a property name
     * @param propName name of property
     * @return double the double associated with the propName in game props
     */
    public double getPropDouble(String propName) {
        return Double.parseDouble(GAME_PROPS.getProperty(propName));
    }

    /** This method is used return a string given a property name
     * @param propName name of property
     * @return string the string associated with the propName in game props
     */
    public String getPropString(String propName) {
        return GAME_PROPS.getProperty(propName);
    }

    /** This method is used to retrieve a point object (converted from a string) given a property name
     * @param propName name of property
     * @return Point returns the Point object associated with the property name
     */
    // Returns a point given a property name
    public Point getPropCoord(String propName){
        return getCoord(GAME_PROPS.getProperty(propName));
    }

    /** This method is used to convert a string to a Point object
     * @param coordString string to be converted
     * @return Point returns point that is converted from string
     */
    public Point getCoord(String coordString){

        String[] parts = coordString.split(",");

        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    /** method used to retrieve which room the player has to start at after entering a door associated with propName
     * @param propName the name of the property associated with the door
     * @return Room returns the room the player has to start at after entering a door associated with propName
     */
    public Room getPropConnectedRoom(String propName) {

        String[] parts = GAME_PROPS.getProperty(propName).split(",");

        // Check which room the door is connected to from game.properties
        for(Room room: game.getRooms()){
            if(Objects.equals(room.getLabel(), parts[2])){
                return room;
            }
        }

        return null;
    }

    /** method used to retrieve number of coins when given a raw string derived from propName elsewhere associated
     * with a treasure chest
     * @param coordString string that was derived from propName elsewhere associated with a treasure chest
     * @return int returns number of coins associated with the given coordString
     */
    public int getTreasureCoins(String coordString){

        String[] parts = coordString.split(",");

        return Integer.parseInt(parts[2]);

    }

    /** This method is used to get a font object, given size as font style remains same across game.
     * @param fontSize size of the font
     * @return Font returns a font object of the given fontSize
     */
    public Font getFont(String fontSize) {
        return new Font(this.getPropString("font"), this.getPropInt(fontSize));
    }

    /** This method is used return a string given a property name
     * @param propName name of property
     * @return string the string associated with the propName in message props
     */
    public String getMessageProp(String propName) {
        return MESSAGE_PROPS.getProperty(propName);
    }

    /** This method creates and returns a list of obstacle objects based on propName and using image specified
     * @param propName name of the property associated with the obstacle
     * @param image the image of the obstacle
     * @return Obstacle[] returns a list of obstacles object based on propName and using image specified
     */
    public Obstacle[] getObstacleList(String propName, String image){
        String zero = "0";
        String[] pointStrings;
        Obstacle[] obstacleList  = new Obstacle[0];
        Point point;

        // If at least 1 object exists
        if((GAME_PROPS.getProperty(propName).compareTo(zero)) != 0){

            pointStrings = GAME_PROPS.getProperty(propName).split(";");
            int length = pointStrings.length;

            obstacleList = new Obstacle[length];

            for(int i = 0; i < length; i++) {
                point = getCoord(pointStrings[i]);
                // Convert points to obstacles using image & point
                obstacleList[i] = new Obstacle(point, new Image(image), game);
            }

        }

        return obstacleList;
    }

    /** This method creates and returns a list of river objects based on propName by getting coordinates' string,
     * splitting them, converting them to points and turning them into river objects.
     * @param propName name of the property associated with the rivers' coordinates
     * @return River[] returns a list of river objects based on propName
     */
    public River[] getRiverList(String propName){
        String zero = "0";
        String[] pointStrings;
        River[] riverList  = new River[0];
        Point point;

        // If at least 1 object exists
        if((GAME_PROPS.getProperty(propName).compareTo(zero)) != 0){

            pointStrings = GAME_PROPS.getProperty(propName).split(";");
            int length = pointStrings.length;

            riverList = new River[length];

            for(int i = 0; i < length; i++) {
                point = getCoord(pointStrings[i]);
                riverList[i] = new River(point, new Image("res/river.png"), game);
            }
        }

        return riverList;
    }

    /** This method creates and returns a list of TreasureBox objects based on propName by getting coordinates' string,
     * splitting them, converting them to points and turning them into TreasureBox objects.
     * @param propName name of the property associated with the TreasureBox coordinates
     * @return TreasureBox[] returns a list of TreasureBox objects based on propName
     */
    public TreasureBox[] getTreasureBoxes(String propName){
        String zero = "0";
        String[] pointStrings;
        TreasureBox[] treasureBoxes  = new TreasureBox[0];
        Point point;
        int coin;

        // If at least 1 object exists
        if((GAME_PROPS.getProperty(propName).compareTo(zero)) != 0){

            pointStrings = GAME_PROPS.getProperty(propName).split(";");

            int length = pointStrings.length;
            treasureBoxes = new TreasureBox[length];

            for(int i = 0; i < length; i++) {
                point = getCoord(pointStrings[i]);
                coin = getTreasureCoins(pointStrings[i]);
                treasureBoxes[i] = new TreasureBox(point, game, new Image("res/treasure_box.png"), coin);
            }
        }

        return treasureBoxes;
    }

    /** This method creates and returns a list of Point objects based on propName by getting coordinates' string,
     * splitting them, converting them to points and storing them in the list.
     * @param propName name of the property associated with the Points' coordinates
     * @return ArrayList<Point> returns a list of Point objects based on propName
     */
    // Creates and returns a list of points based on propName.
    public ArrayList<Point> getPoints(String propName){
        String zero = "0";
        String[] pointStrings;
        ArrayList<Point> pointList = new ArrayList<>();
        Point point;

        // If at least 1 object exists
        if((GAME_PROPS.getProperty(propName).compareTo(zero)) != 0){

            pointStrings = GAME_PROPS.getProperty(propName).split(";");
            int length = pointStrings.length;

            for(int i = 0; i < length; i++) {
                point = getCoord(pointStrings[i]);
                pointList.add(new Point(point.x, point.y));
            }
        }

        return pointList;
    }

}
