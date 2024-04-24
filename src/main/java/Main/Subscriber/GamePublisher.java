package Main.Subscriber;

import Main.Models.Game;
import Main.Models.GameStatus;

public class GamePublisher extends Publisher<Game> {

    @Override
    protected void onStateChanged(Game newState) {
        state = newState;
    }
}
