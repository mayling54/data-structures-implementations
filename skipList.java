import java.util.Random;
public class SkipList<T extends Comparable<T>> {
    private Node<T> head;
    private static final int NUM_TRACKS = 4;
    private static final double PROBABILITY = 0.5; // 50% chance of promotion
    private Random random = new Random();

    // Nested Node class with array of forward pointers
    private static class Node<T> {
        T data;
        Node<T>[] next; // Array of forward pointers

        @SuppressWarnings("unchecked")
        Node(T data) {
            this.data = data;
            this.next = new Node[NUM_TRACKS];
        }

        @Override
        public String toString() {
            return "[" + data + "]";
        }
    }
    public SkipList() {
        head = new Node<>(null); // Sentinel node with null data
    }

    private int getNumTracks() {
        int level = 1;

        // Keep "flipping coins" while we get "heads"
        while (level < NUM_TRACKS && random.nextDouble() < PROBABILITY) {
            level++;
        }

        return level;
    }

    public boolean contains(T value) {
        Node<T> curr = head;

        // Start from highest track and work down
        for (int track = NUM_TRACKS - 1; track >= 0; track--) {
            // Move forward on current track as far as possible
            while (curr.next[track] != null && curr.next[track].data.compareTo(value) < 0) {
                curr = curr.next[track];
            }

            // Check if we found the value
            if (curr.next[track] != null && curr.next[track].data.equals(value)) {
                return true;
            }
        }

        return false;
    }
    /**
     * Find previous nodes on each track for insertion.
     * Returns array of previous nodes for each track.
     * prevNodes[i] is the node that should point to the new node on track i.
     */
    @SuppressWarnings("unchecked")
    private Node<T>[] findPrevNodes(T value) {
        Node<T>[] prevNodes = new Node[NUM_TRACKS];
        Node<T> curr = head;

        // Start from highest track and work down
        for (int track = NUM_TRACKS - 1; track >= 0; track--) {
            // Move forward on current track as far as possible
            while (curr.next[track] != null && curr.next[track].data.compareTo(value) < 0) {
                curr = curr.next[track];
            }
            prevNodes[track] = curr;
        }

        return prevNodes;
    }

    /**
     * Insert value into skip list
     * @param value the value to insert
     */
    public void insert(T value) {
        Node<T> newNode = new Node<>(value);

        int numTracks = getNumTracks();
        Node<T>[] prevNodes = findPrevNodes(value);

        // Insert on tracks 0 through (numTracks-1)
        for (int track = 0; track < numTracks; track++) {
            Node<T> prev = prevNodes[track];
            newNode.next[track] = prev.next[track];
            prev.next[track] = newNode;
        }
    }

    /**
     * Remove value from skip list
     * @param value the value to remove
     */
    public void remove(T value) {
        Node<T>[] prevNodes = findPrevNodes(value);

        // Delete on tracks 0 through (NUM_TRACKS-1)
        for (int track = 0; track < NUM_TRACKS; track++) {
            Node<T> prev = prevNodes[track];
            Node<T> curr = prev.next[track];
            if (curr != null && curr.data.equals(value)) {
                prev.next[track] = curr.next[track];
            }
        }
    }

}
