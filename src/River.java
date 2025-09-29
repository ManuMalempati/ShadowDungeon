import bagel.Image;
import bagel.util.Point;

public class River extends Entity {
    private final ShadowDungeon game = this.getGame();
    private final Player player = game.getPlayer();

    public River(Point position, Image image, ShadowDungeon game) {
        super(position, game, image);
    }

    public void update(){

        // If playerSprite touches the river, then we reduce health.
        if(player.touches(this) && (!player.getPlayerType().equals("marine"))){
            player.setHealth(player.getHealth() - game.getConfig().getPropDouble("riverDamagePerFrame"));
        }

        // Draw image
        super.update();

    }

}
