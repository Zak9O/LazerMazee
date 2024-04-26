package Main.Subscriber;

import Main.Models.Game;


public class GamePublisher extends Publisher<Game> {

    @Override
    protected Game onStateChanged(Game newState) {
        return newState;
    }
}
