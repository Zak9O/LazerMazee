package Model.GameEngine;

import Model.Verifier.Laser;

public class GameModeResult {
  public final GameModeStatusCode statusCode;
  public final Laser laser;

  public GameModeResult(GameModeStatusCode statusCode, Laser laser) {
    this.statusCode = statusCode;
    this.laser = laser;
  }
}
