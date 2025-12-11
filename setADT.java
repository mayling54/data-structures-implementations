public class ArraySet<T> implements Set<T> {
    private T[] data;
    private int numElements;
    private static final int DEFAULT_CAPACITY = 10;

    @SuppressWarnings("unchecked")
    public ArraySet() {
        this.data = (T[]) new Object[DEFAULT_CAPACITY];
        this.numElements = 0;
    }

    @Override
    public boolean has(T element) {
        for (int i = 0; i < numElements; i++) {
            if (data[i].equals(element)) { //.equals to check if data and elements are equal
                return true;
            }
        }
        return false;
    }

    @Override
p   ublic boolean insert(T element) {
        if (has(element)) {
            return false; // Element already exists.
        }

        if (numElements == data.length) {
            grow(); // Grow the array if it's full.
        }

        data[numElements] = element;
        numElements++;
        return true;
    }

    @SuppressWarnings("unchecked")  
    private void grow() {
        // Create a new array, typically double the size.
        int newCapacity = data.length * 2;
        T[] newData = (T[]) new Object[newCapacity];

        // Copy elements from the old array to the new one.
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }

        // Replace the old array with the new one.
        data = newData;
    }

    @Override
    public boolean remove(T element) {
        int targetIndex = -1;
        for (int i = 0; i < numElements; i++) {
            if (data[i].equals(element)) {
                targetIndex = i;
                break;
            }
        }

        if (targetIndex == -1) {
            return false; // Element not found.
        }

        // Shift elements to the left to fill the gap.
        for (int i = targetIndex; i < numElements - 1; i++) {
            data[i] = data[i + 1];
        }

        numElements--;
        data[numElements] = null; // Help the garbage collector.
        return true;
    }

    @Override
    public int size() {
        return this.numElements;
    }
}

public class LinkedSet<T> implements Set<T> {
    private Node head;
    private int numElements;

    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    public LinkedSet() {
        this.head = null;
        this.numElements = 0;
    }

    @Override
    public boolean has(T element) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(element)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public boolean insert(T element) {
        if (has(element)) {
            return false; // Element already exists.
        }

        // Add the new element to the front of the list.
        Node newNode = new Node(element);
        newNode.next = head;
        head = newNode;

        numElements++;
        return true;
    }
    @Override
    public boolean remove(T element) {
        if (head == null) {
            return false;
        }

        // Special case: removing the head node.
        if (head.data.equals(element)) {
            head = head.next;
            numElements--;
            return true;
        }

        // General case: removing a node in the middle or at the end.
        Node previous = head;
        Node current = head.next;
        while (current != null) {
            if (current.data.equals(element)) {
                previous.next = current.next; // Bypass the current node.
                numElements--;
                return true;
            }
            previous = current;
            current = current.next;
        }

        return false; // Element not found.
    }
    @Override
    public int size() {
        return this.numElements;
    }
}
