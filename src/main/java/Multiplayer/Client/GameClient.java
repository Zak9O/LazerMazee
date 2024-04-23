package Multiplayer.Client;

import Multiplayer.Game;
import Multiplayer.Player;
import Multiplayer.Subscriber.Publisher;
import Multiplayer.Subscriber.Subscriber;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.handler.invocation.reactive.ReturnValueHandlerConfigurer;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandler;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.CompletableFuture;

public class GameClient {

    private final WebSocketStompClient stompClient;
    private StompSession session;
    private final Publisher publisher;

    public GameClient(Subscriber subscriber) {
        stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
        publisher = new Publisher();
        publisher.subscribe(subscriber);
    }

    public CompletableFuture<Void> connectToServer() {
        return stompClient.connectAsync("ws://localhost:8080/server", new STOMPController()).thenApply(session -> {
            this.session = session;
            GameHandler gameHandler = new GameHandler(publisher);
            session.subscribe("/topic/sessions", gameHandler);
            return gameHandler;
        }).thenApply(gameHandler -> {
            CompletableFuture<Void> future = CompletableFuture.supplyAsync(() -> {
                while (true) {
                    try {
                        System.out.println("Checking subscription");
                        session.send("/app/checkSubscription", "");
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            gameHandler.subscriptionCheck.thenApply(v -> {
                future.complete(null);
                return null;
            });
            future.join();
            System.out.println("Subscription confirmed");
            return null;
        });
    }

    public void stop() {
        stompClient.stop();
    }

    public void sendSubscriptionCheck() {
        session.send("/app/checkSubscription", "");
    }

    public void joinGame(Player player) {
        session.send("/app/joinGame", player);
    }

    public void startGame() {
        session.send("/app/startGame", "");
    }

    public void endGame(Player player) {
        session.send("/app/endGame", player);
    }

    public void triggerUpdate() {
        session.send("/app/triggerUpdate", "");
    }

    public static void main(String[] args) {
        GameClient gameClient = new GameClient(new Subscriber() {
            @Override
            public void update(Game game) {
                System.out.println("Game updated");
            }
        });
        gameClient.connectToServer().join();
    }
}
