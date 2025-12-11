public class SortedLinkedSet<T extends Comparable<T>> implements SortedSet<T> {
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

    public SortedLinkedSet() {
        this.head = null;
        this.numElements = 0;
    }

    @Override
    public boolean has(T element) {
        Node current = head;
        while (current != null) {
            int comparison = current.data.compareTo(element);
            if (comparison == 0) {
                return true; // Found the element
            }
            if (comparison > 0) {
                return false; // We've passed where the element would be
            }
            current = current.next;
        }
        return false; // Reached the end without finding it
    }

    @Override
    public boolean insert(T element) {
        // Case 1: Empty list
        if (head == null) {
            head = new Node(element);
            numElements++;
            return true;
        }

        // Case 2: Insert at the front
        int headComparison = element.compareTo(head.data);
        if (headComparison < 0) {
            Node newNode = new Node(element);
            newNode.next = head;
            head = newNode;
            numElements++;
            return true;
        }
        if (headComparison == 0) {
            return false; // Duplicate
        }

        // Case 3: Insert in the middle or at the end
        Node previous = head;
        Node current = head.next;

        while (current != null) {
            int comparison = element.compareTo(current.data);
            if (comparison == 0) {
                return false; // Duplicate found
            }
            if (comparison < 0) {
                // Found the insertion point
                break;
            }
            previous = current;
            current = current.next;
        }

        // Insert between previous and current
        Node newNode = new Node(element);
        newNode.next = current;
        previous.next = newNode;
        numElements++;
        return true;
    }

    @Override
    public boolean remove(T element) {
        if (head == null) {
            return false;
        }

        // Special case: removing the head
        if (head.data.compareTo(element) == 0) {
            head = head.next;
            numElements--;
            return true;
        }

        // General case: find and remove
        Node previous = head;
        Node current = head.next;

        while (current != null) {
            int comparison = current.data.compareTo(element);
            if (comparison == 0) {
                // Found it - remove by bypassing
                previous.next = current.next;
                numElements--;
                return true;
            }
            if (comparison > 0) {
                // We've passed where it would be - not in the set
                return false;
            }
            previous = current;
            urrent = current.next;
        }

        return false; // Not found
    }

    @Override
    public int size() {
        return this.numElements;
    }

    @Override
    public SortedSet<T> union(SortedSet<T> other) {
        // We need access to the internal structure, so cast to our implementation
        if (!(other instanceof SortedLinkedSet)) {
            throw new IllegalArgumentException("Can only union with another SortedLinkedSet");
        }

        SortedLinkedSet<T> otherSet = (SortedLinkedSet<T>) other;
        SortedLinkedSet<T> result = new SortedLinkedSet<T>();

        Node current1 = this.head;
        Node current2 = otherSet.head;

        // Merge the two sorted lists
        while (current1 != null && current2 != null) {
            int comparison = current1.data.compareTo(current2.data);

            if (comparison < 0) {
                // Element from first set is smaller
                result.insertAtEnd(current1.data);
                current1 = current1.next;
            } else if (comparison > 0) {
                // Element from second set is smaller
                result.insertAtEnd(current2.data);
                current2 = current2.next;
            } else {
                // Elements are equal, add only once
                result.insertAtEnd(current1.data);
                current1 = current1.next;
                current2 = current2.next;
            }
        }

        // Add remaining elements from first set
        while (current1 != null) {
            result.insertAtEnd(current1.data);
            current1 = current1.next;
        }

        // Add remaining elements from second set
        while (current2 != null) {
            result.insertAtEnd(current2.data);
            current2 = current2.next;
        }

        return result;
    }

    // Helper method to insert at the end efficiently
    private void insertAtEnd(T element) {
        Node newNode = new Node(element);

        if (head == null) {
            head = newNode;
        } else {
            // Find the last node and append
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        numElements++;
    }
    @Override
    public SortedSet<T> intersection(SortedSet<T> other) {
        if (!(other instanceof SortedLinkedSet)) {
            throw new IllegalArgumentException("Can only intersect with another SortedLinkedSet");
        }

        SortedLinkedSet<T> otherSet = (SortedLinkedSet<T>) other;
        SortedLinkedSet<T> result = new SortedLinkedSet<T>();

        Node current1 = this.head;
        Node current2 = otherSet.head;
        Node resultTail = null;

        // Find common elements using two-pointer technique
        while (current1 != null && current2 != null) {
            int comparison = current1.data.compareTo(current2.data);

            if (comparison == 0) {
                // Found a match! Add to result
                Node newNode = new Node(current1.data);
                if (result.head == null) {
                    result.head = newNode;
                    resultTail = newNode;
                } else {
                    resultTail.next = newNode;
                    resultTail = newNode;
                }
                result.numElements++;

                // Advance both pointers
                current1 = current1.next;
                current2 = current2.next;
            } else if (comparison < 0) {
                // First element is smaller, advance first pointer
                current1 = current1.next;
            } else {
                // Second element is smaller, advance second pointer
                current2 = current2.next;
            }
        }

        // No need to process remaining elements - they can't be in both sets
        return result;
    }
    @Override
    public SortedSet<T> difference(SortedSet<T> other) {
        if (!(other instanceof SortedLinkedSet)) {
            throw new IllegalArgumentException("Can only compute difference with another SortedLinkedSet");
        }

        SortedLinkedSet<T> otherSet = (SortedLinkedSet<T>) other;
        SortedLinkedSet<T> result = new SortedLinkedSet<T>();

        Node current1 = this.head;      // Elements we might include
        Node current2 = otherSet.head;  // Elements to exclude
        Node resultTail = null;

        // Process elements while both sets have remaining elements
        while (current1 != null && current2 != null) {
            int comparison = current1.data.compareTo(current2.data);

            if (comparison < 0) {
                // Element from first set is smaller - it's not in second set, so include it
                Node newNode = new Node(current1.data);
                if (result.head == null) {
                    result.head = newNode;
                    resultTail = newNode;
                } else {
                    resultTail.next = newNode;
                    resultTail = newNode;
                }
                result.numElements++;
                current1 = current1.next;
            } else if (comparison == 0) {
                // Elements are equal - this means first set element IS in second set, so exclude it
                current1 = current1.next;
                current2 = current2.next;
            } else {
                // Element from second set is smaller - advance second pointer (skip it)
                current2 = current2.next;
            }
        }

        // Add all remaining elements from first set (they can't be in second set)
        while (current1 != null) {
            Node newNode = new Node(current1.data);
            if (result.head == null) {
                result.head = newNode;
                resultTail = newNode;
            } else {
                resultTail.next = newNode;
                resultTail = newNode;
            }
            result.numElements++;
            current1 = current1.next;
        }

        // No need to process remaining elements from second set - we don't want them anyway

        return result;
    }

}
