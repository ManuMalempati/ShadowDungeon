import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.util.Point;
import bagel.util.Rectangle;

public class Player extends Entity{

    private int coins;
    private double health;
    private final double speed;
    private Point previousPlayerPos;
    private Image playerSpriteRight;
    private Image playerSpriteLeft;
    private String playerType;
    private double damageRate;
    private int weaponLevel;
    private int keyCount;

    // We need to be able to access all game properties
    private final ShadowDungeon game;

    public String getPlayerType() {
        return playerType;
    }

    public void setPlayerType(String playerType) {
        this.playerType = playerType;
        if(playerType.equals("marine")){
            playerSpriteLeft =  new Image("res/marine_right.png");
            playerSpriteRight =  new Image("res/marine_left.png");
        }
        else if(playerType.equals("robot")){
            playerSpriteLeft =  new Image("res/robot_right.png");
            playerSpriteRight =  new Image("res/robot_left.png");
        }
    }

    public int getWeaponLevel() {
        return weaponLevel;
    }

    public void setWeaponLevel(int weaponLevel) {
        this.weaponLevel = weaponLevel;
    }

    public int getKeyCount() {
        return keyCount;
    }

    public void setKeyCount(int keyCount) {
        this.keyCount = keyCount;
    }

    protected Player(ShadowDungeon game) {
        super(game.getConfig().getPropCoord("player.start"), game, new Image("res/player_right.png"));
        this.game = game;
        this.coins = game.getConfig().getPropInt("initialCoins");
        this.health = game.getConfig().getPropDouble("initialHealth");
        this.playerSpriteRight = new Image("res/player_right.png");
        this.playerSpriteLeft = new Image("res/player_left.png");
        this.playerType = "default";
        this.speed = game.getConfig().getPropDouble("movingSpeed");
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        if (coins >= 0) {
            this.coins = coins;
        }
    }

    public double getHealth() {
        return health;
    }

    public void setHealth(double health) {

        this.health = health;

        // If player is out of health, send to the endRoom
        if(health <= 0){
            game.getEndRoom().setJustEntered(true);
            game.getEndRoom().setFullyUnlocked(false);
            game.setCurrentRoom(game.getEndRoom(), game.getConfig().getPropCoord("player.start"));
        }

        if (health >= -0.2 && health <= 100) {
            this.health = health;
        }

    }

    // Get PlayerPos is already defined in entity (parent) class. setting playerPosition is different to Entity position
    public void setPlayerPos(Point playerPos) {

        // Store previous point as well for future reference
        this.previousPlayerPos = getPos();
        setPos(new Point(playerPos.x, playerPos.y));

    }

    public Point getPreviousPlayerPos(){
        return previousPlayerPos;
    }

    public boolean checkCollision(double x, double y){

        Point point = new Point(x, y);

        // 1. Check if player is going outside the window range
        Rectangle playerBox = this.getImage().getBoundingBoxAt(point);
        if(playerBox.left() < 0 || playerBox.top() < 0 || playerBox.right() > game.getConfig()
                .getPropInt("window.width") || playerBox.bottom() > game.getConfig()
                .getPropInt("window.height")){
            return false;
        }

        // 2. Check if any obstacle in the room is colliding with playerSprite
        return !game.getCurrentRoom().collidesWithObstacle(point);
    }

    public void update(Input input) {

        // Update position on input and set boundaries
        if (input.isDown(Keys.A) && checkCollision(getPos().x - speed, getPos().y)) {
            Point newPos = new Point(getPos().x - speed, getPos().y);
            setPlayerPos(newPos);
        }
        if (input.isDown(Keys.D) && checkCollision(getPos().x + speed, getPos().y)) {
            Point newPos = new Point(getPos().x + speed, getPos().y);
            setPlayerPos(newPos);
        }
        if (input.isDown(Keys.W)  && checkCollision(getPos().x, getPos().y - speed)) {
            setPlayerPos(new Point(getPos().x, getPos().y - speed));
        }
        if (input.isDown(Keys.S) && checkCollision(getPos().x, getPos().y + speed)) {
            setPlayerPos(new Point(getPos().x, getPos().y + speed));
        }

        // Update Sprite's location and redraw based on mouse position
        if (input.getMouseX() >= getPos().x){
            setImage(playerSpriteRight);
        }
        else{
            setImage(playerSpriteLeft);
        }

        getImage().draw(getPos().x, getPos().y);
    }
}
