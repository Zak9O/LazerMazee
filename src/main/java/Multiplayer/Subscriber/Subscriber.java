package Multiplayer.Subscriber;

import Multiplayer.Game;

public interface Subscriber<T> {
    
    public void update(T state);
}
