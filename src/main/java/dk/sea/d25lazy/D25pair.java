package dk.sea.d25lazy;

public class D25pair <T, V extends Vehicle>{
    private T no;
    private V value;

    public T getNo() {
        return no;
    }

    public void setNo(T no) {
        this.no = no;
    }

    public V getValue() {
        return value;
    }

    public void setValue(V value) {
        this.value = value;
    }

    public D25pair(T no, V value) {
        this.no = no;
        this.value = value;
    }
}
