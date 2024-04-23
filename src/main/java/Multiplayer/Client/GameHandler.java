package Multiplayer.Client;

import Multiplayer.Game;
import Multiplayer.GameStatus;
import Multiplayer.Subscriber.Publisher;
import Multiplayer.Subscriber.UpdateResult;
import com.sun.source.tree.WhileLoopTree;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;
import java.util.concurrent.CompletableFuture;

public class GameHandler implements StompFrameHandler {

    public final CompletableFuture<Void> subscriptionCheck;
    private final Publisher publisher;

    public GameHandler(Publisher publisher) {
        this.publisher = publisher;
        this.subscriptionCheck = CompletableFuture.supplyAsync(() -> {
            while (true) {
                try {
                    System.out.println("run");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }

    @Override
    public Type getPayloadType(StompHeaders headers) {
        return Game.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        System.out.println("Received a session update");
        Game game = (Game) payload;
        if (game.isSubscriptionCheck) {
            subscriptionCheck.complete(null);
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
        } else if (game.status == GameStatus.PLAYER_JOINED) {
            System.out.println("Player joined: " + game.players.get(game.players.size() - 1).name);
        }
        publisher.notifySubscribers(game);
    }
}
