package Multiplayer.Client;

import Multiplayer.Game;
import Multiplayer.GameStatus;
import Multiplayer.Subscriber.GamePublisher;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

public class GameHandler implements StompFrameHandler {

    private final GamePublisher gamePublisher;

    public GameHandler(GamePublisher gamePublisher) {
        this.gamePublisher = gamePublisher;
    }

    @Override
    public Type getPayloadType(StompHeaders headers) {
        return Game.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        gamePublisher.stateChanged((Game) payload);
    }
}
