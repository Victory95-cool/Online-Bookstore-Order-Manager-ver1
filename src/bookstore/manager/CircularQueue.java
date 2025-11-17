package bookstore.manager;

import bookstore.models.Order;
import java.util.Arrays;

/**
 * Fixed-capacity circular queue for Order objects.
 */
public class CircularQueue {
    private final Order[] data;
    private int head = 0;
    private int tail = 0;
    private int size = 0;
    private final int capacity;

    public CircularQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("capacity>0");
        this.capacity = capacity;
        this.data = new Order[capacity];
    }

    public void enqueue(Order o) {
        if (o == null) throw new IllegalArgumentException("order null");
        if (isFull()) throw new IllegalStateException("Queue full");
        data[tail] = o;
        tail = (tail + 1) % capacity;
        size++;
    }

    public Order dequeue() {
        if (isEmpty()) return null;
        Order r = data[head];
        data[head] = null;
        head = (head + 1) % capacity;
        size--;
        return r;
    }

    public Order peek() { return isEmpty() ? null : data[head]; }
    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == capacity; }
    public int size() { return size; }
    public int getCapacity() { return capacity; }

    @Override
    public String toString() {
        return "CircularQueue{size=" + size + ",cap=" + capacity + ",head=" + head + ",tail=" + tail + ",data=" + Arrays.toString(data) + "}";
    }
}
