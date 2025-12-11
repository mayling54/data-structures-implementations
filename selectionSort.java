//iterative selection sort
public static void selectionSort(int[] arr) {
    for (int i = 0; i < arr.length - 1; i++) {
        // Find minimum in arr[i..n-1]
        int minIndex = i;
        for (int j = i + 1; j < arr.length; j++) {
            if (arr[j] < arr[minIndex]) {
                minIndex = j;
            }
        }

        // Swap minimum to position i
        int temp = arr[i];
        arr[i] = arr[minIndex];
        arr[minIndex] = temp;
    }
}

//recursive selection sort
public static void selectionSortRecursive(int[] arr) {
    selectionSortHelper(arr, 0);
}

private static void selectionSortHelper(int[] arr, int start) {
    // Base case: If start reaches end of array, we're done
    if (start >= arr.length - 1) {
        return;
    }

    // Find index of minimum element in arr[start..n-1]
    int minIndex = findMinIndex(arr, start);

    // Swap minimum element with element at start
    int temp = arr[start];
    arr[start] = arr[minIndex];
    arr[minIndex] = temp;

    // Recursively sort the rest of the array
    selectionSortHelper(arr, start + 1);
}

private static int findMinIndex(int[] arr, int start) {
    int minIndex = start;
    for (int i = start + 1; i < arr.length; i++) {
        if (arr[i] < arr[minIndex]) {
            minIndex = i;
        }
    }
    return minIndex;
}

//recursive findMinIndex
private static int findMinIndexRecursive(int[] arr, int start, int end) {
    // Base case: Only one element in range
    if (start == end) {
        return start;
    }

    // Recursively find min in arr[start+1..end]
    int minInRest = findMinIndexRecursive(arr, start + 1, end);

    // Compare arr[start] with the min of the rest
    if (arr[start] < arr[minInRest]) {
        return start;
    } else {
        return minInRest;
    }
}

