package Model.Subscriber;

public interface Subscriber<T> {

  void update(T state);
}
