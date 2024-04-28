package View.Controllers;

import Main.Difficulty;
import Main.GameEngine;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;

import javafx.scene.control.Button;

public class SceneLevelChooseController {
    private final GameEngine gameEngine;

    public SceneLevelChooseController() {
        gameEngine = new GameEngine();
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void setIsOnlineGame(boolean b) {
    }
}
