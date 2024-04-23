package Multiplayer.Subscriber;

import Multiplayer.Game;
import Multiplayer.GameStatus;

import java.util.ArrayList;
import java.util.List;

public class Publisher {
    
    private final List<Subscriber> subscribers = new ArrayList<>();
    
    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }
    
    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
    }
    
    public void notifySubscribers(Game game) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(game);
        }
    }
    
    
}
