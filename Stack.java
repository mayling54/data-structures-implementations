public class ArrayStack<T> implements Stack<T> {
    private T[] data;
    private int numElements;    // Number of elements currently in stack
    private static final int DEFAULT_CAPACITY = 100;

    @SuppressWarnings("unchecked")
    public ArrayStack() {
        data = (T[]) new Object[DEFAULT_CAPACITY];
        numElements = 0;        // Stack starts empty
    }

    @Override
    public void push(T element) {
        if (numElements >= data.length) {
            throw new RuntimeException("Stack is full");
        }
        data[numElements] = element;
        numElements++;
    }

    @Override
    public void pop() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot pop from empty stack");
        }
        numElements--;
        // Optional: clear the reference to help garbage collection
        data[numElements] = null;
    }

    @Override
    public T top() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot peek at empty stack");
        }
        return data[numElements - 1];
    }

    @Override
    public boolean empty() {
        return numElements == 0;
    }
}
