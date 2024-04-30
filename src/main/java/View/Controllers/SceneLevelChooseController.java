package View.Controllers;

import Main.GameEngine;

public class SceneLevelChooseController {
    private final GameEngine gameEngine;

    public SceneLevelChooseController(GameEngine gameEngine) {
        this.gameEngine = gameEngine;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

    public void setIsOnlineGame(boolean b) {
    }
}
