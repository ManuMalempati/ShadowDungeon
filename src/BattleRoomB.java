import bagel.Image;
import bagel.Input;
import bagel.util.Point;

import java.util.Arrays;

/** BattleRoomA is a type of BattleRoom that has its own enemies, entities and doors
 */
public class BattleRoomB extends BattleRoom {

    /** This function is used to instantiate battle room B with all its corresponding entities
     * @param game a copy of game object
     * @param label identifier for type of BattleRoom
     */
    public BattleRoomB(ShadowDungeon game, String label) {
        super(game, label);

        // Initialise all gameObjects
        super.addEntities(Arrays.asList(game.getConfig().getObstacleList("wall.B", "res/wall.png")));
        super.addEntities(Arrays.asList(game.getConfig().getRiverList("river.B")));

        // Initialise TreasureBox
        super.addEntities(Arrays.asList(game.getConfig().getTreasureBoxes("treasurebox.B")));

        // Get all tables
        for(Point point: game.getConfig().getPoints("table.B")){
            super.addEntity(new Table(point, game));
        }

        // Get all basket
        for(Point point: game.getConfig().getPoints("basket.B")){
            super.addEntity(new Basket(point, game, game.getConfig().getPropInt("basketCoin")));
        }
    }

    /** A method to set the 2 doors which can be called to initialise them only after battleRoomB has been initialised.
     */
    public void setDoors(){

        setPrimaryDoor(new Door(game.getConfig().getPropCoord("primarydoor.B"), game, game.getConfig().getPropConnectedRoom("primarydoor.B"), true));
        setSecondaryDoor(new Door(game.getConfig().getPropCoord("secondarydoor.B"), game, game.getConfig().getPropConnectedRoom("secondarydoor.B"), false));

        // Locked doors are also entities/obstacles
        addEntity(getPrimaryDoor());
        addEntity(getSecondaryDoor());

    }

    /** This method renders and updates the doors and entities in the room
     * @param input input object to track the input of the user
     */
    @Override
    public void update(Input input) {

        updateDoors(getPrimaryDoor(), getSecondaryDoor());

        super.update(input);

    }

    /** This method spawns all the required enemies and marks them as spawned
     */
    public void spawnEnemies(){
        // Ad KeyBulletKin
        super.addEntity(new KeyBulletKin(game, new Image("res/key_bullet_kin.png"),
                game.getConfig().getPropDouble("keyBulletKinSpeed"),
                game.getConfig().getPropDouble("keyBulletKinHealth"),
                game.getConfig().getPoints("keyBulletKin.B")
        ));

        // Add some ashenBulletKin enemies
        for(Point point: game.getConfig().getPoints("ashenBulletKin.B")){
            super.addEntity(new ShooterEnemy(
                    point,
                    game,
                    new Image("./res/ashen_bullet_kin.png"),
                    game.getConfig().getPropDouble("ashenBulletKinHealth"),
                    game.getConfig().getPropDouble("ashenBulletKinShootFrequency"),
                    game.getConfig().getPropInt("ashenBulletKinCoin")));
        }

        // Add some bulletKin enemies
        for(Point point: game.getConfig().getPoints("bulletKin.B")){
            super.addEntity(new ShooterEnemy(
                    point,
                    game,
                    new Image("./res/bullet_kin.png"),
                    game.getConfig().getPropDouble("bulletKinHealth"),
                    game.getConfig().getPropDouble("bulletKinShootFrequency"),
                    game.getConfig().getPropInt("bulletKinCoin")));
        }

        setSpawnedEnemies(true);
    }
}
