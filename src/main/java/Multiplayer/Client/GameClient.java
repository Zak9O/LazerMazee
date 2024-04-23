package Multiplayer.Client;

import Multiplayer.Player;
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

    private SubscriptionChecker subscriptionChecker ;
    
    public GameClient() {
        stompClient = new WebSocketStompClient(new StandardWebSocketClient());
        stompClient.setMessageConverter(new MappingJackson2MessageConverter());
    }

    public CompletableFuture<Boolean> connectToServer() {
        return stompClient.connectAsync("ws://localhost:8080/server", new STOMPController()).thenApply(session -> {
            this.session = session;
            subscriptionChecker = new SubscriptionChecker(session);
            session.subscribe("/topic/sessions", new GameHandler(subscriptionChecker));
            return true;
        }).exceptionally(e -> {
            System.out.println("Failed to connect to the server");
            System.out.println(e.getMessage());
            return false;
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

    public static void main(String[] args) {
        GameClient gameClient = new GameClient();
        gameClient.connectToServer().join();
    }
}
