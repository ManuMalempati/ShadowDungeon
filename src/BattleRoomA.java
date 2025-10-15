import bagel.Image;
import bagel.Input;
import bagel.util.Point;

import java.util.Arrays;

/** BattleRoomA is a type of BattleRoom that has its own enemies, entities and doors
 */
public class BattleRoomA extends BattleRoom {

    /** This function is used to instantiate the first battle room with all entities
     * @param game a copy of game object
     * @param label identifier for type of BattleRoom
     */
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

    /** A method to set the 2 doors which can be called to initialise them only after battleRoomA has been initialised.
     */
    public void setDoors(){

        setPrimaryDoor(new Door(game.getConfig().getPropCoord("primarydoor.A"), game, game.getConfig().getPropConnectedRoom("primarydoor.A"), true));
        setSecondaryDoor( new Door(game.getConfig().getPropCoord("secondarydoor.A"), game, game.getConfig().getPropConnectedRoom("secondarydoor.A"), false));

        addEntity(getPrimaryDoor());
        addEntity(getSecondaryDoor());

    }

    /** This methodupdates & renders the doors and entities in the room
     * @param input input object to track the input of the user
     */
    @Override
    public void update(Input input) {

        updateDoors(getPrimaryDoor(), getSecondaryDoor());

        super.update(input);

    }

    /** A method to spawn all the enemies in room, as specified in app.properties
     */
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
