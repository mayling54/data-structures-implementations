public class ArrayQueue<T> implements Queue<T> {
    private T[] data;
    private int front;
    private int numElements;
    private static final int DEFAULT_CAPACITY = 100;

    @SuppressWarnings("unchecked")
    public ArrayQueue() {
        data = (T[]) new Object[DEFAULT_CAPACITY];
        front = 0;
        numElements = 0;
    }

    @Override
    public void enqueue(T element) {
        if (numElements >= data.length) {
            throw new RuntimeException("Queue is full");
        }
        int back = (front + numElements) % data.length; //important!! Remeber to mod out data.length
        data[back] = element;
        numElements++;
    }

    @Override
    public void dequeue() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot dequeue from empty queue");
        }
        data[front] = null;
        front = (front + 1) % data.length; // important!
        numElements--;
    }

    @Override
    public T front() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot peek at empty queue");
        }
        return data[front];
    }

    @Override
    public boolean empty() {
        return numElements == 0;
    }
}

//Dynamic circular Queue!!!!!!!!!!!!!!!!!!!!!!!!
public class DynamicArrayQueue<T> implements Queue<T> {
    private T[] data;
    private int front;
    private int numElements;
    private static final int DEFAULT_CAPACITY = 4;  // Smaller for testing

    @SuppressWarnings("unchecked")
    public DynamicArrayQueue() {
        data = (T[]) new Object[DEFAULT_CAPACITY];
        front = 0;
        numElements = 0;
    }

    @Override
    public void enqueue(T element) {
        if (numElements >= data.length) {
            resize();
        }
        int back = (front + numElements) % data.length;
        data[back] = element;
        numElements++;
    }

    @Override
    public void dequeue() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot dequeue from empty queue");
        }
        data[front] = null;
        front = (front + 1) % data.length;
        numElements--;
    }

    @Override
    public T front() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot peek at empty queue");
        }
        return data[front];
    }

    @Override
    public boolean empty() {
        return numElements == 0;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        T[] newData = (T[]) new Object[data.length * 2];
        for (int i = 0; i < numElements; i++) {
            int oldIndex = (front + i) % data.length;
            newData[i] = data[oldIndex];
        }
        data = newData;
        front = 0;
    }
}
