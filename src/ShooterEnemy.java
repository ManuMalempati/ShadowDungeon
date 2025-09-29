import bagel.Image;
import bagel.util.Point;

public class ShooterEnemy extends Enemy implements Shootable,Destroyable{
    private final double shootFrequency;
    private int framesSinceLastShot;
    private final int coins;

    public ShooterEnemy(Point entityPos, ShadowDungeon game, Image entitySprite, double health, double shootFrequency, int coins) {
        super(entityPos, game, entitySprite, health);
        this.shootFrequency = shootFrequency;
        this.coins = coins;
    }

    @Override
    public void shoot(double damageRate, double speed, Point target) {
        Missile bullet = new Missile(
                getPos(),
                getGame(),
                getGame().getConfig().getPropDouble("fireballSpeed"),
                getGame().getConfig().getPropDouble("fireballDamage"),
                "fireball", new Image("./res/fireball.png"),
                target);
        getGame().getCurrentRoom().addEntity(bullet);
    }

    @Override
    public void update() {
        framesSinceLastShot += 1;

        // Dont start shooting until player is not touching door anymore
        if(!getGame().getCurrentRoom().getJustEntered()){
            if(framesSinceLastShot == shootFrequency){
                // Shoot at player
                shoot(getDamageOnContact(), shootFrequency, getGame().getPlayer().getPos());
                framesSinceLastShot = 0;
            }
        }

        super.update();
    }

    @Override
    public void uponHit(double damageRate) {
        setHealth(getHealth() - damageRate);
        if(getHealth() <= 0){
            getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + coins);

            // 5 extra coins for robot
            if(getGame().getPlayer().getPlayerType().equals("robot")){
                getGame().getPlayer().setCoins(getGame().getPlayer().getCoins() + 5);
            }
        }
    }

}
