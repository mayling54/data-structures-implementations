public class ArrayMap<K, V> implements Map<K, V> {
    private Pair[] data;
    private int numPairs;
    private static final int DEFAULT_CAPACITY = 10;

    private static class Pair {
        Object key;   // We use Object to avoid generic array issues
        Object value;

        Pair(Object k, Object v) {
            this.key = k;
            this.value = v;
        }
    }

    @SuppressWarnings("unchecked")
    public ArrayMap() {
        this.data = new Pair[DEFAULT_CAPACITY];
        this.numPairs = 0;
    }

    private int findKeyIndex(K key) { //core helper function
        for (int i = 0; i < numPairs; i++) {
            if (data[i].key.equals(key)) {
                return i;
            }
        }
        return -1; // Key not found
    }

    @Override
    public boolean has(K key) {
        if (key == null) {
            return false;
        }
        return findKeyIndex(key) != -1;
    }

    @SuppressWarnings("unchecked")
    @Override
    public V get(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = findKeyIndex(key);
        if (index == -1) {
            throw new IllegalArgumentException("Key not found: " + key);
        }

        return (V) data[index].value;
    }

    @Override
    public void insert(K key, V value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        if (has(key)) {
            throw new IllegalArgumentException("Key already exists: " + key);
        }

        if (numPairs == data.length) {
            grow(); // Grow the array if it's full
        }

        data[numPairs] = new Pair(key, value);
        numPairs++;
    }

    private void grow() {
        // Create a new array, typically double the size
        int newCapacity = data.length * 2;
        Pair[] newData = new Pair[newCapacity];

        // Copy pairs from the old array to the new one
        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }

        // Replace the old array with the new one
        data = newData;
    }

    @Override
    public void put(K key, V value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = findKeyIndex(key);
        if (index != -1) {
            // Key exists, update the value
            data[index].value = value;
        } else {
            // Key doesn't exist, insert new pair
            if (numPairs == data.length) {
                grow();
            }
            data[numPairs] = new Pair(key, value);
            numPairs++;
        }
    }
    @SuppressWarnings("unchecked")
    @Override
    public V remove(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        int index = findKeyIndex(key);
        if (index == -1) {
            throw new IllegalArgumentException("Key not found: " + key);
        }

        V oldValue = (V) data[index].value;

        // Swap with the last element instead of shifting
        numPairs--;
        if (index != numPairs) {  // Only swap if not removing the last element
            data[index] = data[numPairs];
        }
        data[numPairs] = null; // Help the garbage collector

        return oldValue;
    }

    @Override
    public int size() {
        return this.numPairs;
    }

    @Override
    public Iterator<K> iterator() {
        return new ArrayMapIterator();
    }

    private class ArrayMapIterator implements Iterator<K> {
        private int currentIndex;

        public ArrayMapIterator() {
            this.currentIndex = 0;
        }

        @Override
        public boolean hasNext() {
            return currentIndex < numPairs;
        }

        @SuppressWarnings("unchecked")
        @Override
        public K next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            K key = (K) data[currentIndex].key;
            currentIndex++;
            return key;
        }
    }
}
public class LinkedMap<K, V> implements Map<K, V> {
    private Node head;
    private int numPairs;

    private class Node {
        K key;
        V value;
        Node next;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    public LinkedMap() {
        this.head = null;
        this.numPairs = 0;
    }

    private Node findKeyNode(K key) {
        Node current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }
            current = current.next;
        }
        return null; // Key not found
    }

    @Override
    public boolean has(K key) {
        if (key == null) {
            return false;
        }
        return findKeyNode(key) != null;
    }

    @Override
    public V get(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        Node node = findKeyNode(key);
        if (node == null) {
            throw new IllegalArgumentException("Key not found: " + key);
        }

        return node.value;
    }

    @Override
    public void insert(K key, V value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        if (has(key)) {
            throw new IllegalArgumentException("Key already exists: " + key);
        }

        // Add the new pair to the front of the list
        Node newNode = new Node(key, value);
        newNode.next = head;
        head = newNode;

        numPairs++;
    }

    @Override
    public void put(K key, V value) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        Node node = findKeyNode(key);
        if (node != null) {
            // Key exists, update the value
            node.value = value;
        } else {
            // Key doesn't exist, insert new pair at the front
            Node newNode = new Node(key, value);
            newNode.next = head;
            head = newNode;
            numPairs++;
        }
    }
    @Override
    public V remove(K key) throws IllegalArgumentException {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }

        if (head == null) {
            throw new IllegalArgumentException("Key not found: " + key);
        }

        // Special case: removing the head node
        if (head.key.equals(key)) {
            V oldValue = head.value;
            head = head.next;
            numPairs--;
            return oldValue;
        }

        // General case: removing a node in the middle or at the end
        Node previous = head;
        Node current = head.next;
        while (current != null) {
            if (current.key.equals(key)) {
                V oldValue = current.value;
                previous.next = current.next; // Bypass the current node
                numPairs--;
                return oldValue;
            }
            previous = current;
            current = current.next;
        }

        throw new IllegalArgumentException("Key not found: " + key);
    }

    @Override
    public int size() {
        return this.numPairs;
    }

    @Override
    public Iterator<K> iterator() {
        return new LinkedMapIterator();
    }

    private class LinkedMapIterator implements Iterator<K> {
        private Node current;

        public LinkedMapIterator() {
            this.current = head;
        }

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public K next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            K key = current.key;
            current = current.next;
            return key;
        }
    }

}
