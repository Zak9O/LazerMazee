package View.Controllers;

import Main.GameEngine;

public class SceneStartController {
    private final GameEngine gameEngine;

    public SceneStartController() {
        gameEngine = new GameEngine();
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

}

