package Multiplayer.Subscriber;

import Multiplayer.Game;

import java.util.ArrayList;
import java.util.List;

public abstract class Publisher<T> {

    protected T state;

    private final List<Subscriber<T>> subscribers = new ArrayList<>();

    public void subscribe(Subscriber<T> subscriber) {
        subscribers.add(subscriber);
    }

    public void unsubscribe(Subscriber<T> subscriber) {
        subscribers.remove(subscriber);
    }

    private void notifySubscribers() {
        for (Subscriber<T> subscriber : subscribers) {
            subscriber.update(state);
        }
    }

    public void stateChanged(T newState) {
        onStateChanged(newState);
        notifySubscribers();
    }
    
    protected abstract void onStateChanged(T newState);
}