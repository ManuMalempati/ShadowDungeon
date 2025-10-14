import bagel.Image;
import bagel.Input;
import bagel.Keys;
import bagel.MouseButtons;
import bagel.util.Point;
import bagel.util.Rectangle;

/** This class is used to instantiate player object who is a combatant and can shoot
 */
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
    private final ShadowDungeon game;

    /** This function is used to get the type of player (marine or robot)
     * @return String returns which type the player is
     */
    public String getPlayerType() {
        return playerType;
    }

    /** This function is used to retrieve the damage that is dealt by player's bullet
     * @return double this returns the damage rate
     */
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

    /** This function is used to set the type of player and the associated image
     * @param playerType the type of player (marine or robot)
     */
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

    /** This function is used to get the weapon level
     * @return int this returns the level of the weapon, the player currently has
     */
    public int getWeaponLevel() {
        return weaponLevel;
    }

    /** This function is used to set the weapon level
     * @param weaponLevel the weapon level that needs to be set
     */
    public void setWeaponLevel(int weaponLevel) {
        this.weaponLevel = weaponLevel;
    }

    /** This function is used to get the number of keys the player has left to use
     * @return int this returns the number of keys the player has left to use
     */
    public int getKeyCount() {
        return keyCount;
    }

    /** This function is used to set the number of keys the player has left to use
     * @param keyCount the new number of keys the player has left to use
     */
    public void setKeyCount(int keyCount) {
        this.keyCount = keyCount;
    }

    /** This is a constructor to initialise the player based on all the properties defined in app.properties
     * @param game a copy of the game object
     */
    public Player(ShadowDungeon game) {
        super(game.getConfig().getPropCoord("player.start"), game, new Image("res/player_right.png"), game.getConfig().getPropDouble("initialHealth"));
        this.game = game;
        this.coins = game.getConfig().getPropInt("initialCoins");
        this.playerSpriteRight = new Image("res/player_right.png");
        this.playerSpriteLeft = new Image("res/player_left.png");
        this.playerType = "default";
        this.speed = game.getConfig().getPropDouble("movingSpeed");
        this.firingRate = game.getConfig().getPropInt("bulletFreq");
    }

    /** This method is used to get the coins earned by the player so far
     * @return int this returns the coins earned by the player so far
     */
    public int getCoins() {
        return coins;
    }

    /** This method is used to set the coins earned by the player so far
     * @param coins the new amount of coins earned by the player so far
     */
    public void setCoins(int coins) {
        if (coins >= 0) {
            this.coins = coins;
        }
    }

    /** This method is used to set the health of the player and handle functionality upon change of health
     * @param health the new health level to set
     */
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

    /** This function is used to set the new position of the player and store the current position
     * @param playerPos the new position of the player to be set
     */
    public void setPlayerPos(Point playerPos) {
        this.previousPlayerPos = getPos();
        setPos(new Point(playerPos.x, playerPos.y));
    }

    /** This function is used to get the position of the player previously
     * @return Point this returns the previous position of player
     */
    public Point getPreviousPlayerPos(){
        return previousPlayerPos;
    }

    /** This function checks for collision between the player and anything that the player cannot pass through
     * @param x the x position of the player
     * @param y the y position of the player
     * @return boolean this returns whether the player is colliding with something that they cannot pass through
     */
    public boolean checkCollision(double x, double y){

        Point point = new Point(x, y);

        /* This checks if the player is trying to go out of the window */
        Rectangle playerBox = this.getImage().getBoundingBoxAt(point);
        if(playerBox.left() < 0 || playerBox.top() < 0 || playerBox.right() > game.getConfig()
                .getPropInt("window.width") || playerBox.bottom() > game.getConfig()
                .getPropInt("window.height")){
            return false;
        }

        return !game.getCurrentRoom().collidesWithObstacle(point);
    }

    /** This function is used to launch a bullet from the player towards a target at a specific speed
     * @param damageRate the damage dealt by the missile upon hitting an enemy
     * @param speed the rate at which the missile moves
     * @param target the point towards which the missile travels
     */
    @Override
    public void shoot(double damageRate, double speed, Point target) {
        if(framesSinceLastShot >= firingRate){
            framesSinceLastShot = 0;
            Missile bullet = new Missile(getPos(), getGame(), speed, damageRate, "bullet", new Image("./res/bullet.png"), target);
            getGame().getCurrentRoom().addEntity(bullet);
        }
    }

    /** This function renders the player on the screen and moves player according to user input
     * @param input the Input to track user input
     */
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
