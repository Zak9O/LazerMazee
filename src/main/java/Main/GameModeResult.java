package Main;

import Main.Verifier.Laser;

public class GameModeResult {
    public GameModeResult(GameModeStatusCode statusCode, Laser laser) {
        this.statusCode = statusCode;
        this.laser = laser;
    }

    public final GameModeStatusCode statusCode;

    public final Laser laser;
}
