package Multiplayer.Client;

import Multiplayer.Player;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;

import java.util.concurrent.CompletableFuture;

public class STOMPController extends StompSessionHandlerAdapter {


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
