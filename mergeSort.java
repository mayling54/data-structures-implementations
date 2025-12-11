public static void mergeSort(int[] arr) {
    int n = arr.length;

    // Iterate through sublist sizes: 1, 2, 4, 8, 16, ...
    for (int size = 1; size < n; size *= 2) {

        // Merge adjacent sublists of current size
        for (int leftStart = 0; leftStart < n - size; leftStart += 2 * size) {

            // Calculate boundaries for current merge
            int mid = leftStart + size - 1;
            int rightEnd = Math.min(leftStart + 2 * size - 1, n - 1);

            // Extract left and right sublists
            int[] left = extractSubarray(arr, leftStart, mid);
            int[] right = extractSubarray(arr, mid + 1, rightEnd);

            // Merge and copy back to original array
            int[] merged = merge(left, right);
            copyBack(merged, arr, leftStart);
        }
    }
}

// Helper method to extract a subarray
private static int[] extractSubarray(int[] arr, int start, int end) {
    int[] subarray = new int[end - start + 1];
    for (int i = 0; i < subarray.length; i++) {
        subarray[i] = arr[start + i];
    }
    return subarray;
}

// Helper method to copy merged result back to original array
private static void copyBack(int[] merged, int[] arr, int startIndex) {
    for (int i = 0; i < merged.length; i++) {
        arr[startIndex + i] = merged[i];
    }
}

// Reuse our merge method from earlier
public static int[] merge(int[] left, int[] right) {
    int[] result = new int[left.length + right.length];
    int leftIndex = 0, rightIndex = 0, resultIndex = 0;

    while (leftIndex < left.length && rightIndex < right.length) {
        if (left[leftIndex] <= right[rightIndex]) {
            result[resultIndex] = left[leftIndex];
            leftIndex++;
        } else {
            result[resultIndex] = right[rightIndex];
            rightIndex++;
        }
        resultIndex++;
    }

    while (leftIndex < left.length) {
        result[resultIndex] = left[leftIndex];
        leftIndex++;
        resultIndex++;
    }

    while (rightIndex < right.length) {
        result[resultIndex] = right[rightIndex];
        rightIndex++;
        resultIndex++;
    }

    return result;
}

//recursive merge sort
public static void mergeSort(int[] arr) {
    // Handle empty array
    if (arr.length == 0) {
        return;
    }

    mergeSortHelper(arr, 0, arr.length - 1);
}

private static void mergeSortHelper(int[] arr, int left, int right) {
    // Base case: Single element or empty range
    if (left >= right) {
        return;
    }

    // Find the middle point
    int mid = left + (right - left) / 2;

    // Recursively sort the left half
    mergeSortHelper(arr, left, mid);

    // Recursively sort the right half
    mergeSortHelper(arr, mid + 1, right);

    // Merge the two sorted halves
    merge(arr, left, mid, right);
}

private static void merge(int[] arr, int left, int mid, int right) {
    // Create single temporary array to hold the merged result
    int size = right - left + 1;
    int[] temp = new int[size];

    // Pointers for left half, right half, and temp array
    int i = left;      // Start of left half
    int j = mid + 1;   // Start of right half
    int k = 0;         // Start of temp array

    // Merge elements from both halves into temp array
    while (i <= mid && j <= right) {
        if (arr[i] <= arr[j]) {
            temp[k] = arr[i];
            i++;
        } else {
            temp[k] = arr[j];
            j++;
        }
        k++;
    }

    // Copy remaining elements from left half (if any)
    while (i <= mid) {
        temp[k] = arr[i];
        i++;
        k++;
    }

    // Copy remaining elements from right half (if any)
    while (j <= right) {
        temp[k] = arr[j];
        j++;
        k++;
    }

    // Copy merged result back to original array
    for (int index = 0; index < size; index++) {
        arr[left + index] = temp[index];
    }
}

