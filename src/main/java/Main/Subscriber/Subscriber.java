package Main.Subscriber;

public interface Subscriber<T> {
    
    public void update(T state);
}
