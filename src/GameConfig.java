import bagel.Font;
import bagel.Image;
import bagel.util.Point;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Properties;

// helper config class to retrieve properties
public class GameConfig {
    private final Properties GAME_PROPS;
    private final Properties MESSAGE_PROPS;
    private final ShadowDungeon game;

    public GameConfig(Properties gameProps, Properties messageProps, ShadowDungeon game) {

        this.GAME_PROPS = gameProps;
        this.MESSAGE_PROPS = messageProps;
        this.game = game;

    }

    // helper functions to retrieve properties

    // Returns an integer given a property name
    public int getPropInt(String propName) {
        return Integer.parseInt(GAME_PROPS.getProperty(propName));
    }

    // Returns a double given a property name
    public double getPropDouble(String propName) {
        return Double.parseDouble(GAME_PROPS.getProperty(propName));
    }

    // Returns a string given a property name
    public String getPropString(String propName) {
        return GAME_PROPS.getProperty(propName);
    }

    // Returns a point given a property name
    public Point getPropCoord(String propName){
        return getCoord(GAME_PROPS.getProperty(propName));
    }

    // Given a coordinate string, this returns a point
    public Point getCoord(String coordString){

        String[] parts = coordString.split(",");

        return new Point(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]));
    }

    // Return which room the player has to start at after entering this door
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

    // Returns treasure coin amount given
    public int getTreasureCoins(String coordString){

        String[] parts = coordString.split(",");

        return Integer.parseInt(parts[2]);

    }

    // Returns Font object, given size, font style remains same across game.
    public Font getFont(String fontSize) {
        return new Font(this.getPropString("font"), this.getPropInt(fontSize));
    }

    // Returns message from the message properties
    public String getMessageProp(String propName) {
        return MESSAGE_PROPS.getProperty(propName);
    }

    // Creates and returns a list of obstacles object based on propName and using image specified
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

    // Creates and returns a list of rivers based on propName.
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

    // Creates and returns a list of treasureBoxes based on propName.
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
