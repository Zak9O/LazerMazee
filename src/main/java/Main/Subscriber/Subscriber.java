package Main.Subscriber;

import Main.Models.Game;

public interface Subscriber<T> {
    
    public void update(T state);

    void update(Game state);
}
