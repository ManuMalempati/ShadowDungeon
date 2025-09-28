import bagel.Image;
import bagel.Input;

import java.util.Arrays;

public class BattleRoomB extends Room {

    public BattleRoomB(ShadowDungeon game, String label) {
        super(game, label);

        // Initialise all gameObjects
        super.addEntities(Arrays.asList(game.getConfig().getObstacleList("wall.B", "res/wall.png")));
        super.addEntities(Arrays.asList(game.getConfig().getRiverList("river.B")));

        // Initialise keyFob and treasureBox
        super.addEntity(new KeyBulletKin(game,
                new Image("res/key_bullet_kin.png"),
                game.getConfig().getPropDouble("keyBulletKinSpeed"),
                game.getConfig().getPropDouble("keyBulletKinHealth"),
                game.getConfig().getPoints("keyBulletKin.B"),
                game.getConfig().getPropDouble("riverDamagePerFrame")
        ));

        super.addEntities(Arrays.asList(game.getConfig().getTreasureBoxes("treasurebox.B")));
    }

    public void setDoors(){

        setPrimaryDoor(new Door(game.getConfig().getPropCoord("primarydoor.B"), game, game.getConfig().getPropConnectedRoom("primarydoor.B"), true));
        setSecondaryDoor(new Door(game.getConfig().getPropCoord("secondarydoor.B"), game, game.getConfig().getPropConnectedRoom("secondarydoor.B"), false));

        // Locked doors are also entities/obstacles
        addEntity(getPrimaryDoor());
        addEntity(getSecondaryDoor());

    }

    @Override
    public void update(Input input) {

        updateDoors(getPrimaryDoor(), getSecondaryDoor());

        super.update(input);

    }
}
