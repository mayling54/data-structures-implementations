public class SimpleHashSet {
    private String[] table;
    private int size;  // Number of elements currently stored

    public SimpleHashSet(int capacity) {
        this.table = new String[capacity];
        this.size = 0;
    }

    // Hash function: convert string to valid array index
    private int hash(String key) {
        return Math.floorMod(key.hashCode(), table.length);
    }

    // Insert a string into the set
    public void insert(String key) {
        int index = hash(key);
        table[index] = key;
        size++;
    }

    // Check if a string is in the set
    public boolean contains(String key) {
        int index = hash(key);
        return table[index] != null && table[index].equals(key);
    }

    public int size() {
        return size;
    }
}

//Chained Hash set 
import java.util.LinkedList;

public class ChainedHashSet<E> {
    private LinkedList<E>[] table;
    private int size;  // Number of elements in the set
    private int capacity;  // Size of the array

    /**
     * Constructs a new ChainedHashSet with the given capacity.
     * @param capacity the size of the hash table array
     */
    @SuppressWarnings("unchecked")
    public ChainedHashSet(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        // Create array of LinkedLists
        // We need the cast because we can't create generic arrays directly
        this.table = (LinkedList<E>[]) new LinkedList[capacity];

        // Initialize each slot with an empty LinkedList
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
    }

    /**
     * Default constructor creates a hash table with capacity 10.
     */
    public ChainedHashSet() {
        this(10);
    }

    /**
     * Hash function: converts an element to a valid array index.
     * @param element the element to hash
     * @return the index where this element belongs
     */
    private int hash(E element) {
        // Use the element's hashCode() and map it to [0, capacity-1]
        return Math.floorMod(element.hashCode(), capacity);
    }

    /**
     * Inserts an element into the set.
     * Does nothing if the element already exists (Set property).
     * @param element the element to insert
     */
    public void insert(E element) {
        int index = hash(element);
        LinkedList<E> chain = table[index];

        // Check if element already exists (Set uniqueness constraint)
        if (chain.contains(element)) {
            return;  // Already in the set, don't add duplicate
        }

        // Add to the front of the chain (O(1) operation)
        chain.addFirst(element);
        size++;
    }


    /**
     * Checks if an element exists in the set.
     * @param element the element to search for
     * @return true if the element is in the set, false otherwise
     */
    public boolean contains(E element) {
        int index = hash(element);
        LinkedList<E> chain = table[index];
        return chain.contains(element);
    }


    /**
     * Removes an element from the set.
     * @param element the element to remove
     * @return true if the element was removed, false if it wasn't in the set
     */
    public boolean remove(E element) {
        int index = hash(element);
        LinkedList<E> chain = table[index];

        boolean removed = chain.remove(element);
        if (removed) {
            size--;
        }
        return removed;
    }


    /**
     * Returns the number of elements in the set.
     * @return the number of elements
     */
    public int size() {
        return size;
    }

    /**
     * Checks if the set is empty.
     * @return true if the set contains no elements
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns a string representation showing the internal structure.
     * Useful for debugging and understanding how chaining works.
     * @return string representation of the hash table
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ChainedHashSet:\n");
        for (int i = 0; i < capacity; i++) {
            sb.append("  [").append(i).append("] → ");
            sb.append(table[i].toString());
            sb.append("\n");
        }
        sb.append("Size: ").append(size);
        return sb.toString();
    }
}

//Linear Probing
public class LinearProbingHashSet<E> {
    private static final Object TOMBSTONE = new Object();

    private E[] table;       // Store elements (including tombstones)
    private int size;        // Number of real elements (not tombstones)
    private int capacity;    // Size of the array

    /**
     * Constructs a hash set with the given capacity.
     */
    @SuppressWarnings("unchecked")
    public LinearProbingHashSet(int capacity) {
        this.capacity = capacity;
        this.table = (E[]) new Object[capacity];
        this.size = 0;
    }

    private int hash(E element) {
        return Math.floorMod(element.hashCode(), capacity);
    }
    
    /**
     * Default constructor with capacity 10.
     */
    public LinearProbingHashSet() {
        this(10);
    }

    private int nextCapacity(int current) {
        for (int prime : PRIMES) {
            if (prime > current) {
                return prime;
            }
        }
        return current * 2 + 1;  // Fallback
    }

    /**
     * Resize the hash table to a larger capacity and rehash all elements.
     */
    @SuppressWarnings("unchecked")
    private void resize() {
        // Save old table
        LinkedList<E>[] oldTable = table;
        int oldCapacity = capacity;

        // Create new table with larger capacity
        capacity = nextCapacity(capacity);
        table = (LinkedList<E>[]) new LinkedList[capacity];
        for (int i = 0; i < capacity; i++) {
            table[i] = new LinkedList<>();
        }
        size = 0;  // Reset size, will be incremented as we reinsert

        // Rehash all elements from old table
        for (int i = 0; i < oldCapacity; i++) {
            for (E element : oldTable[i]) {
                insert(element);  // Reinsert into new table
            }
        }
    }

    public boolean insert(E element) {
        int index = hash(element);
        LinkedList<E> chain = table[index];

        // Check for duplicate
        if (chain.contains(element)) {
            return false;
        }

        // Insert element
        chain.addFirst(element);
        size++;

        // Check if we need to resize
        double loadFactor = (double) size / capacity;
        if (loadFactor > LOAD_FACTOR_THRESHOLD) {
            resize();
        }

        return true;
    }

    /**
     * Checks if an element exists in the set.
     */
    public boolean contains(E element) {
        if (element == null) {
            return false;
        }

        int index = hash(element);
        int probeCount = 0;

        // Probe until we find null (not tombstone!)
        while (table[index] != null) {
            // Check if this is the element (skip tombstones)
            if (table[index] != TOMBSTONE && table[index].equals(element)) {
                return true;
            }

            index = (index + 1) % capacity;
            probeCount++;

            if (probeCount >= capacity) {
                return false;
            }
        }

        return false;  // Hit null, element not in set
    }

    /**
     * Removes an element from the set.
     * Returns true if removed, false if not found.
     */
    public boolean remove(E element) {
        if (element == null) {
            return false;
        }

        int index = hash(element);
        int probeCount = 0;

        // Probe until we find null
        while (table[index] != null) {
            // If we found the element, mark it as tombstone
            if (table[index] != TOMBSTONE && table[index].equals(element)) {
                table[index] = TOMBSTONE;
                size--;
                return true;
            }

            index = (index + 1) % capacity;
            probeCount++;

            if (probeCount >= capacity) {
                return false;
            }
        }

        return false;  // Hit null, element not found
    }

    /**
     * Returns the number of elements in the set.
     */
    public int size() {
        return size;
    }

    /**
     * Checks if the set is empty.
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Returns the load factor (real elements / capacity).
     */
    public double loadFactor() {
        return (double) size / capacity;
    }

    /**
     * Counts tombstones (for analysis/debugging).
     */
    public int countTombstones() {
        int count = 0;
        for (int i = 0; i < capacity; i++) {
            if (table[i] == TOMBSTONE) {
                count++;
            }
        }
        return count;
    }

    /**
     * String representation showing internal structure.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("LinearProbingHashSet (capacity=").append(capacity);
        sb.append(", size=").append(size);
        sb.append(", tombstones=").append(countTombstones()).append("):\n");

        for (int i = 0; i < capacity; i++) {
            sb.append("  [").append(i).append("] → ");
            if (table[i] == null) {
                sb.append("null");
            } else if (table[i] == TOMBSTONE) {
                sb.append("TOMBSTONE");
            } else {
                sb.append(table[i]);
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}

