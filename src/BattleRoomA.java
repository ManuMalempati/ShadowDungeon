import bagel.Image;
import bagel.Input;
import bagel.util.Point;

import java.util.Arrays;

public class BattleRoomA extends BattleRoom {

    public BattleRoomA(ShadowDungeon game, String label) {

        super(game, label);

        // Initialise all gameObjects
        super.addEntities(Arrays.asList(game.getConfig().getObstacleList("wall.A", "res/wall.png")));
        super.addEntities(Arrays.asList(game.getConfig().getRiverList("river.A")));

        // Initialise treasureBox
        super.addEntities(Arrays.asList(game.getConfig().getTreasureBoxes("treasurebox.A")));

        // Get all tables
        for(Point point: game.getConfig().getPoints("table.A")){
            super.addEntity(new Table(point, game));
        }

        // Get all baskets
        for(Point point: game.getConfig().getPoints("basket.A")){
            super.addEntity(new Basket(point, game, game.getConfig().getPropInt("basketCoin")));
        }

    }

    // Set a function to be called, door can be initialised only after battleRoomA has been initialised.
    public void setDoors(){

        setPrimaryDoor(new Door(game.getConfig().getPropCoord("primarydoor.A"), game, game.getConfig().getPropConnectedRoom("primarydoor.A"), true));
        setSecondaryDoor( new Door(game.getConfig().getPropCoord("secondarydoor.A"), game, game.getConfig().getPropConnectedRoom("secondarydoor.A"), false));

        // Adding 2 since there are 2 doors
        addEntity(getPrimaryDoor());
        addEntity(getSecondaryDoor());

    }

    @Override
    public void update(Input input) {

        updateDoors(getPrimaryDoor(), getSecondaryDoor());

        super.update(input);

    }

    public void spawnEnemies(){

        // Ad KeyBulletKin
        super.addEntity(new KeyBulletKin(game, new Image("res/key_bullet_kin.png"),
                game.getConfig().getPropDouble("keyBulletKinSpeed"),
                game.getConfig().getPropDouble("keyBulletKinHealth"),
                game.getConfig().getPoints("keyBulletKin.A")
        ));

        // Add some ashenBulletKin enemies
        for(Point point: game.getConfig().getPoints("ashenBulletKin.A")){
            super.addEntity(new ShooterEnemy(
                    point,
                    game,
                    new Image("./res/ashen_bullet_kin.png"),
                    game.getConfig().getPropDouble("ashenBulletKinHealth"),
                    game.getConfig().getPropDouble("ashenBulletKinShootFrequency"),
                    game.getConfig().getPropInt("ashenBulletKinCoin")));
        }

        // Add some bulletKin enemies
        for(Point point: game.getConfig().getPoints("bulletKin.A")){
            super.addEntity(new ShooterEnemy(
                    point,
                    game,
                    new Image("./res/bullet_kin.png"),
                    game.getConfig().getPropDouble("bulletKinHealth"),
                    game.getConfig().getPropDouble("bulletKinShootFrequency"),
                    game.getConfig().getPropInt("bulletKinCoin")));
        }

        super.setSpawnedEnemies(true);
    }
}
