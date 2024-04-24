package Controllers;

import Main.Models.Game;
import Main.Models.Player;
import Main.Server.GameHandler;
import Main.Server.STOMPController;
import Main.Subscriber.GamePublisher;
import Main.Subscriber.Subscriber;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import java.util.concurrent.CompletableFuture;

public class OnlineGameController {

    private final WebSocketStompClient stompClient;
    private StompSession session;
    private final GamePublisher gamePublisher;

    public OnlineGameController(Subscriber<Game> subscriber) {
        stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
        gamePublisher = new GamePublisher();
        gamePublisher.subscribe(subscriber);
    }

    public CompletableFuture<Void> connectToServer(Player player) {
        return stompClient.connectAsync("ws://localhost:8080/server", new STOMPController()).thenApply(session -> {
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

    public void triggerUpdate() {
        session.send("/app/triggerUpdate", "");
    }

    public static void main(String[] args) {
        OnlineGameController onlineGameController = new OnlineGameController(new Subscriber<Game>() {
            @Override
            public void update(Game game) {
            }
        });
        onlineGameController.connectToServer(new Player("Client")).join();
        while (true) {
            try {
                onlineGameController.triggerUpdate();
                Thread.sleep(2000);
                onlineGameController.startGame();
                Thread.sleep(2000);
                onlineGameController.endGame(new Player("Client2"));
                Thread.sleep(2000);
                onlineGameController.joinGame(new Player("Client"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
