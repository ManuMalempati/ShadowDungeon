import bagel.Image;
import bagel.util.Point;
import bagel.util.Vector2;

import java.util.ArrayList;

public class KeyBulletKin extends Enemy{
    private boolean collectedStatus;
    private final double speed;
    private final double damageOnContact = 0.2;
    private final ArrayList<Point> pathPoints;
    private final ShadowDungeon game = getGame();
    private int currentTarget = 1; // Which point to go to next

    public KeyBulletKin(ShadowDungeon game, Image entitySprite, double speed, double health, ArrayList<Point> pathPoints,
                        double damageOnContact){
        super(pathPoints.get(0), game, entitySprite, health, damageOnContact);
        this.collectedStatus = false;
        this.speed = speed;
        this.pathPoints = pathPoints;
    }

    protected boolean getCollectedStatus(){
        return this.collectedStatus;
    }

    protected void setCollectedStatus(){
        this.collectedStatus = true;
    }

    public void update(Room room){

        // If player touches keyFob and keyFob hasn't been collected then unlock doors
        if(game.getPlayer().touches(this) && !this.getCollectedStatus()){
            this.setCollectedStatus();
            game.getPlayer().setKeyCount(game.getPlayer().getKeyCount() + 1);
            room.setFullyUnlocked(true);
            room.getPrimaryDoor().openDoor();
            room.getSecondaryDoor().openDoor();
        }

        // If not collected yet, we display the image
        if(!collectedStatus && !room.getJustEntered()){
            moveKey();
            super.update();
        }
    }

    private void moveKey(){
        if(getPos().distanceTo(pathPoints.get(currentTarget)) < 0.5){
            currentTarget = (currentTarget+1) % pathPoints.size();
        }

        Vector2 start = new Vector2(getPos().x, getPos().y);
        Vector2 dest = new Vector2(pathPoints.get(currentTarget).x, pathPoints.get(currentTarget).y);

        // Which direction we should move, by subtracting vectors
        Vector2 direction = dest.sub(start);
        Vector2 normDirection = direction.normalised();

        // Add to vector according to speed
        // Make sure not to overshoot the targetPoint
        double stepSize = Math.min(speed, direction.length());
        Vector2 stepVector = normDirection.mul(stepSize);
        start = start.add(stepVector);

        // Set new position after adding
        setPos(start.asPoint());
    }
}
