package Multiplayer.Client;

import Multiplayer.Game;
import Multiplayer.GameStatus;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

public class GameHandler implements StompFrameHandler {

    public GameHandler(SubscriptionChecker checker) {
        this.checker = checker;
        System.out.println("GameHandler created");
    }

    private final SubscriptionChecker checker;

    @Override
    public Type getPayloadType(StompHeaders headers) {
        return Game.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        System.out.println("Received a session update");
        Game game = (Game) payload;
        if (game.isSubscriptionCheck) {
            checker.setSubscribed(true);
            return;
        }
        if (game.status == GameStatus.WAITING) {
            System.out.println("The game is waiting for players");
            System.out.println("Current players: " + game.players.size());
        } else if (game.status == GameStatus.RUNNING) {
            System.out.println("The game is running");
        } else if (game.status == GameStatus.ENDED) {
            System.out.println("The game has ended");
            System.out.println("The winner is: " + game.winner.name);
        }
    }
}
