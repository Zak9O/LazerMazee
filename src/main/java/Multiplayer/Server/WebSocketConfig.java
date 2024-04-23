package Multiplayer.Server;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

// This file enables STOMP. It configures the message broker, here a simple in-memory message broker
// It also registers the endpoint for the WebSocket connection
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        //Topic messages are broadcast to all subscribers
        //Queue messages are sent to a single subscriber
        //It is a convention
        registry.enableSimpleBroker("/topic", "/queue");
        registry.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        //STOMP clients need to connect to this endpoint for the STOMP handshake
        registry.addEndpoint("/server");
    }
}
