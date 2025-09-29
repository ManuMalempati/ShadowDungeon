import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.MouseButtons;
import bagel.util.Point;
import bagel.util.Rectangle;

public class Player extends Combatant implements Shootable{

    private int coins;
    private final double speed;
    private Point previousPlayerPos;
    private Image playerSpriteRight;
    private Image playerSpriteLeft;
    private String playerType;
    private int weaponLevel;
    private int keyCount;
    private int framesSinceLastShot;
    private int firingRate;

    // We need to be able to access all game properties
    private final ShadowDungeon game;

    public String getPlayerType() {
        return playerType;
    }

    public double getDamageRate() {
        if(weaponLevel == 0){
            return game.getConfig().getPropDouble("weaponStandardDamage");
        } else if (weaponLevel == 1) {
            return game.getConfig().getPropDouble("weaponAdvanceDamage");
        } else if (weaponLevel == 2) {
            return game.getConfig().getPropDouble("weaponEliteDamage");
        }
        return game.getConfig().getPropDouble("weaponStandardDamage");
    }

    public void setPlayerType(String playerType) {
        this.playerType = playerType;
        if(playerType.equals("marine")){
            playerSpriteLeft =  new Image("res/marine_left.png");
            playerSpriteRight =  new Image("res/marine_right.png");
        }
        else if(playerType.equals("robot")){
            playerSpriteLeft =  new Image("res/robot_left.png");
            playerSpriteRight =  new Image("res/robot_right.png");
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
        super(game.getConfig().getPropCoord("player.start"), game, new Image("res/player_right.png"), game.getConfig().getPropDouble("initialHealth"));
        this.game = game;
        this.coins = game.getConfig().getPropInt("initialCoins");
        this.playerSpriteRight = new Image("res/player_right.png");
        this.playerSpriteLeft = new Image("res/player_left.png");
        this.playerType = "default";
        this.speed = game.getConfig().getPropDouble("movingSpeed");
        this.firingRate = game.getConfig().getPropInt("bulletFreq");
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        if (coins >= 0) {
            this.coins = coins;
        }
    }

    // Player technically doesn't die when health reaches 0. So we override setHealth function
    @Override
    public void setHealth(double health) {

        super.setHealth(health);

        // If player is out of health, send to the endRoom
        if(getHealth() <= 0){
            game.getEndRoom().setJustEntered(true);
            game.getEndRoom().setFullyUnlocked(false);
            game.setCurrentRoom(game.getEndRoom(), game.getConfig().getPropCoord("player.start"));
        }

        if (getHealth() >= -0.2 && getHealth() <= 100) {
            super.setHealth(health);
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

    @Override
    public void shoot(double damageRate, double speed, Point target) {
        if(framesSinceLastShot >= firingRate){
            framesSinceLastShot = 0;
            Missile bullet = new Missile(getPos(), getGame(), speed, damageRate, "bullet", new Image("./res/bullet.png"), target);
            getGame().getCurrentRoom().addEntity(bullet);
        }
    }

    public void update(Input input) {

        framesSinceLastShot = framesSinceLastShot + 1;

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

        if(input.wasPressed(MouseButtons.LEFT) || input.wasPressed(MouseButtons.RIGHT) || input.wasPressed(MouseButtons.MIDDLE)){
            shoot(getDamageRate(), getGame().getConfig().getPropDouble("bulletSpeed"), input.getMousePosition());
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
