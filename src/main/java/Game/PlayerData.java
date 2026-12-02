package Game;

import java.util.ArrayList;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.files.FileHandle;

/**
 * The PlayerData class is responsible for holding the progression of the player.
 * it is also responsible for the maintaining of the JSON representation of the data, and loading it upon startup.
 * 
 * @author Lane Jacobson
 * @version 1.0
 */
public class PlayerData {
    private int levelUnlocked;
    private ArrayList<Integer> highScores;
    private static boolean testMode = false;

    private static PlayerData instance;

    /**
     * Creates fresh save data with level 1 unlocked and no recorded high scores.
     */
    public PlayerData() {
        levelUnlocked = 1;
        highScores = new ArrayList<>();
    }

    /**
     * Switches to test mode, where nothing is read from or written to the save file.
     * There is no way to turn it back off.
     */
    public static void setTestMode(){
        testMode = true;
    }

    /**
     * Resets the player save data. 
     * @param save true if the save should be reflected on file immediately.
     */
    public static void reset(boolean save){
        instance = new PlayerData();
        if(save)
            saveToFile();
    }

    /**
     * sets the current levels unlocked.
     * @param level the level to set to
     */
    public void setLevel(int level){
        levelUnlocked = level;
    }

    /**
     * sets the highscore of a certain level.
     * @param level the level to set
     * @param score the new highscore to set
     */
    public void setHighScore(int level, int score){
        while(highScores.size() < level){
            highScores.add(0);
        }
        highScores.set(level-1, score);
    }

    /**
     * singleton method to initialize/obtain shared player save data.
     * @return the save data of the player
     */
    public static PlayerData obtainPlayerData(){
        if(instance == null){
            loadFromFile();
        }
        return instance;
    }

    /**
     * loads the data from file into the player data instance.
     * called internally upon first request of the save data.
     */
    private static void loadFromFile(){
        if(testMode){
            // no save file in test mode, so start from fresh data instead of returning null
            instance = new PlayerData();
            return;
        }
        Json json = new Json();
        String path = "./Save/save.json";

        FileHandle file = Gdx.files.local(path);
        if(!file.exists()){
            instance = new PlayerData();
            saveToFile();
            return;
        }else{
            instance = json.fromJson(PlayerData.class, file.readString());
        }
    }

    /**
     * stores/updates the save file of the player.
     * called internally when save data is updated.
     */
    private static void saveToFile(){
        if(testMode)
            return;

        Json json = new Json();
        String path = "./Save/save.json";

        FileHandle file = Gdx.files.local(path);

        String jsonString = json.prettyPrint(instance);

        file.writeString(jsonString, false);
    }

    /**
     * Update level information when a level is completed
     * @param level the level cleared
     * @param score the score obtained
     */
    public void completeLevel(int level, int score) {
        // newly beat level
		if(level == levelUnlocked){
			setHighScore(level, score);
			levelUnlocked++;
            saveToFile();
		}

        // beat old level again
		else if(score > (level <= highScores.size() ? highScores.get(level-1) : 0)){
            setHighScore(level, score);
            saveToFile();
        }
    }

    /**
     * returns the current highest level that is unlocked.
     * @return the highest level unlocked
     */
    public int getLevelUnlocked() {
        return levelUnlocked;
    }

    /**
     * returns the highscore for a level
     * @param level the level of the game
     * @return the highscore as an integer
     * @throws IndexOutOfBoundsException if neither this level nor a later one has a recorded score (MainMenuScreen shows 0 then)
    */
    public int getScore(int level) {
        return highScores.get(level-1);
    }
}
