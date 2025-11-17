package bookstore.manager;

/**
 * Fixed-capacity ArrayStack storing Runnable undo actions.
 */
public class ArrayStack {
    private final Runnable[] data;
    private int top = 0;

    public ArrayStack(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity>0");
        this.data = new Runnable[capacity];
    }

    public void push(Runnable action) {
        if (action == null) throw new IllegalArgumentException("action null");
        if (isFull()) throw new IllegalStateException("Stack full");
        data[top++] = action;
    }

    public Runnable pop() {
        if (isEmpty()) return null;
        Runnable r = data[--top];
        data[top] = null;
        return r;
    }

    public Runnable peek() { return isEmpty() ? null : data[top - 1]; }
    public boolean isEmpty() { return top == 0; }
    public boolean isFull() { return top == data.length; }
    public int size() { return top; }
}
