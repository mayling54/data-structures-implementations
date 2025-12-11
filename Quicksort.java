/**
 * Partition the subarray array[left...right] around the last element as pivot.
 * Rearranges elements so that, upon return, if k is the returned index:
 * - Elements <= pivot are in array[left...k-1]
 * - Elements > pivot are in array[k+1...right]
 * - Pivot is at position k (its final sorted position)
 *
 * @param array the array to partition
 * @param left the starting index of the subarray
 * @param right the ending index of the subarray (inclusive)
 * @return the final index of the pivot element
 */
private static <T extends Comparable<T>> int partition(T[] array, int left, int right) {
    T pivot = array[right];  // Choose last element as pivot
    int p = left - 1;        // Partition index (last element <= pivot)

    // Scan through array from left to right (excluding pivot)
    for (int i = left; i < right; i++) {
        if (array[i].compareTo(pivot) <= 0) {
            p++;                      // Grow the <= region
            swap(array, p, i);        // Move element into <= region
        }
        // If array[i] > pivot, do nothing (stays in > region)
    }

    // Place pivot in its final position
    swap(array, p + 1, right);

    return p + 1;  // Return pivot's final index
}

/**
 * Swap two elements in an array.
 */
private static <T> void swap(T[] array, int i, int j) {
    T temp = array[i];
    array[i] = array[j];
    array[j] = temp;
}

/**
 * Sort the subarray array[left...right] using quick sort.
 */
public static <T extends Comparable<T>> void quickSort(T[] array, int left, int right) {
    // Base case: 0 or 1 element
    if (left >= right) {
        return;
    }

    // Partition: put pivot in final position, divide array
    int pivotIndex = partition(array, left, right);

    // Recursively sort left part (elements <= pivot)
    quickSort(array, left, pivotIndex - 1);

    // Recursively sort right part (elements > pivot)
    quickSort(array, pivotIndex + 1, right);

    // No combine step needed - array is sorted!
}

/**
 * Sort the entire array using quick sort.
 */
public static <T extends Comparable<T>> void quickSort(T[] array) {
    if (array.length == 0) {
        return;
    }
    quickSort(array, 0, array.length - 1);
}

//Best case O(n log n)
//Average O(n log n) because 10-90 still gives log n instead of n
//worst case O(n^2)
//In practice quick sort is usually better than merge sort
//space complexity- best O(log n) worst O(n)


//iterative quick sort
public static <T extends Comparable<T>> void quickSortIterative(T[] array) {
    Stack<Integer> stack = new Stack<>();
    stack.push(0);
    stack.push(array.length - 1);

    while (!stack.isEmpty()) {
        int right = stack.pop();
        int left = stack.pop();

        if (left >= right) continue;

        int pivotIndex = partition(array, left, right);

        // Push left subarray
        stack.push(left);
        stack.push(pivotIndex - 1);

        // Push right subarray
        stack.push(pivotIndex + 1);
        stack.push(right);
    }
}
