package dk.sea.d25lazy;

public class Lazy<T> {
    private LazyHandler<T> lazyHandler = null;
    private T value = null;

    public Lazy(LazyHandler<T> lh)
    {
        this.lazyHandler = lh;
    }

    public T getInstance()
    {
        return value==null?lazyHandler.getValue():value;
    }
}
