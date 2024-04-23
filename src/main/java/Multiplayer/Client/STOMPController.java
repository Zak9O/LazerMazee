package Multiplayer.Client;

import Multiplayer.Player;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;

public class STOMPController extends StompSessionHandlerAdapter {

    private StompSession session;
    private SubscriptionChecker subscriptionChecker;

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        this.session = session;
        subscriptionChecker = new SubscriptionChecker(session);
        System.out.println("Connected to the server with session id: " + session.getSessionId());

        session.subscribe("/topic/sessions", new GameHandler(subscriptionChecker));
        new Thread(() -> {
            subscriptionChecker.awaitConfirmedSubscription();
            System.out.println("Subscription confirmed");
            try {
                Thread.sleep(1000);
                session.send("/app/joinGame", new Player("Player 1"));
                Thread.sleep(1000);
                session.send("/app/joinGame", new Player("Player 2"));
                Thread.sleep(1000);
                session.send("/app/startGame", "");
                Thread.sleep(1000);
                session.send("/app/endGame", new Player("Player 1"));
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    @Override
    public void handleException(StompSession session, StompCommand command, StompHeaders headers, byte[] payload, Throwable exception) {
        System.out.println(exception.getMessage());
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        System.out.println(exception.getMessage());
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        System.out.println("The STOMP controller just handled a frame!");
    }
}
