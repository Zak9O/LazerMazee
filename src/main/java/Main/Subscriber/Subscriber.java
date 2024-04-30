package Main.Subscriber;

import Main.Models.Game;

public interface Subscriber<T> {

  void update(T state);

  void update(Game state);
}
