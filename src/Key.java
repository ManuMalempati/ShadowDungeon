import bagel.Image;
import bagel.util.Point;
import bagel.util.Vector2;

import java.util.ArrayList;

public class Key extends Entity {
    private boolean collectedStatus;
    private final ShadowDungeon game = getGame();

    public Key(Point entityPos, ShadowDungeon game){
        super(entityPos, game, new Image("./res/key.png"));
        this.collectedStatus = false;
    }

    protected boolean getCollectedStatus(){
        return this.collectedStatus;
    }

    protected void setCollectedStatus(){
        this.collectedStatus = true;
    }

    public void update(){

        // If player touches keyFob and keyFob hasn't been collected, update keyCount
        if(game.getPlayer().touches(this) && !this.getCollectedStatus()){
            this.setCollectedStatus();
            game.getPlayer().setKeyCount(game.getPlayer().getKeyCount() + 1);
        }

        // If not collected yet, we display the image
        if(!collectedStatus){
            super.update();
        }
    }
}
