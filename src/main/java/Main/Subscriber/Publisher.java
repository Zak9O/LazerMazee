package Main.Subscriber;

import java.util.ArrayList;
import java.util.List;

public abstract class Publisher<T> {

  private final List<Subscriber<T>> subscribers = new ArrayList<>();
  protected T state;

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
    state = onStateChanged(newState);
    notifySubscribers();
  }

  protected abstract T onStateChanged(T newState);
}
