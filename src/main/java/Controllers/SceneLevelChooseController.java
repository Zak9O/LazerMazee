package Controllers;

import Model.GameEngine.GameEngine;

public class SceneLevelChooseController {
  private final GameEngine gameEngine;

  public SceneLevelChooseController(GameEngine gameEngine) {
    this.gameEngine = gameEngine;
  }

  public GameEngine getGameEngine() {
    return gameEngine;
  }
}
