public class LinkedQueue<T> implements Queue<T> {
    private Node head;  // Front of queue
    private Node tail;  // Back of queue

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public LinkedQueue() {
        head = null;
        tail = null;
    }
    @Override
    public void enqueue(T element) {
        Node newNode = new Node(element);

        if (empty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    @Override
    public void dequeue() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot dequeue from empty queue");
        }

        head = head.next;

        if (head == null) {  // Queue became empty
            tail = null;
        }
    }

    @Override
    public T front() throws EmptyException {
        if (empty()) {
            throw new EmptyException("Cannot peek at empty queue");
        }
        return head.data;
    }

    @Override
    public boolean empty() {
        return head == null;
    }


}
