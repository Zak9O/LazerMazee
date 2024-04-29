package Main.Multiplayer;

import Main.Models.Game;
import Main.Models.Player;
import Server.GameHandler;
import Server.STOMPController;
import Main.Subscriber.GamePublisher;
import Main.Subscriber.Subscriber;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.CompletableFuture;

public class OnlineGameController {
    
    private static OnlineGameController instance;

    private final WebSocketStompClient stompClient;
    private StompSession session;
    private final GamePublisher gamePublisher;
    
    // Constructor is protected to allow for testing even though it violates singleton pattern
    protected OnlineGameController() {
        stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
        gamePublisher = new GamePublisher();
    }
    
    public void addSubscriber(Subscriber<Game> subscriber) {
        gamePublisher.subscribe(subscriber);
    }
    
    public static OnlineGameController getInstance() {
        if (instance == null) {
            instance = new OnlineGameController();
        }
        return instance;
    }

    public CompletableFuture<Void> connectToServer(Player player) {
        return stompClient.connectAsync("ws://lazer-server.egdnafcycmb4gha0.swedencentral.azurecontainer.io:8080/server", new STOMPController()).thenApply(session -> {
            this.session = session;
            subscribeToGame();
            // Allows time for the subscription to be established
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            joinGame(player);
            return null;
        });
    }

    private void subscribeToGame() {
        GameHandler gameHandler = new GameHandler(gamePublisher);
        session.subscribe("/topic/sessions", gameHandler);
    }

    public void stop() {
        stompClient.stop();
    }

    private void joinGame(Player player) {
        session.send("/app/joinGame", player);
    }

    public void startGame() {
        session.send("/app/startGame", "");
    }

    public void endGame(Player player) {
        session.send("/app/endGame", player);
    }

}
