/**
 * Convert an arbitrary array into a max-heap in-place.
 * @param heap the array to heapify
 */
public static <T extends Comparable<T>> void heapify(T[] heap) {
    int n = heap.length;

    // Start from last internal node, work backwards to root
    for (int i = n / 2 - 1; i >= 0; i--) {
        bubbleDown(heap, i, n);
    }
}

/**
 * Bubble down element at index i in a heap of size n.
 * @param heap the array containing the heap
 * @param i the index to bubble down from
 * @param n the effective size of the heap
 */
private static <T extends Comparable<T>> void bubbleDown(T[] heap, int i, int n) {
    while (hasLeft(i, n)) {
        int largerChildIndex = leftIndex(i);

        if (hasRight(i, n) &&
            heap[rightIndex(i)].compareTo(heap[largerChildIndex]) > 0) {
            largerChildIndex = rightIndex(i);
        }

        if (heap[i].compareTo(heap[largerChildIndex]) >= 0) {
            break;  // Heap property satisfied
        }

        swap(heap, i, largerChildIndex);
        i = largerChildIndex;
    }
}

// Helper methods for array navigation
private static int leftIndex(int i) { return 2 * i + 1; }
private static int rightIndex(int i) { return 2 * i + 2; }
private static boolean hasLeft(int i, int n) { return leftIndex(i) < n; }
private static boolean hasRight(int i, int n) { return rightIndex(i) < n; }

private static <T> void swap(T[] arr, int i, int j) {
    T temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;
}
