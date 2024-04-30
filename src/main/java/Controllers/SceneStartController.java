package Controllers;

import Model.GameEngine.GameEngine;
import SavedGames.SaveStatusCodes;

public class SceneStartController {
  private final GameEngine gameEngine;

  public SceneStartController() {
    gameEngine = new GameEngine();
  }

  public GameEngine getGameEngine() {
    return gameEngine;
  }

  public boolean checkLoadStatus(SaveStatusCodes saveStatusCodes) {
    return saveStatusCodes == SaveStatusCodes.GameDataLoaded;
  }
}
