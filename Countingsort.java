public static void countingSortSimple(int[] arr, int k) {
    // Step 1: Count occurrences
    int[] count = new int[k + 1];
    for (int value : arr) {
        count[value]++;
    }

    // Step 2: Overwrite input array with sorted values
    int index = 0;
    for (int value = 0; value <= k; value++) {
        while (count[value] > 0) {
            arr[index++] = value;
            count[value]--;
        }
    }
}
//time complexity O(n+k) k is the size of the counting array you make
//space complexity: O(k)

public static int[] stableCountingSort(int[] arr, int k) {
    int n = arr.length;

    // Step 1: Count occurrences
    int[] count = new int[k + 1];
    for (int value : arr) {
        count[value]++;
    }

    // Step 2: Convert to starting positions
    int total = 0;
    for (int v = 0; v <= k; v++) {
        int oldCount = count[v];
        count[v] = total;
        total += oldCount;
    }

    // Step 3: Place elements at their positions
    int[] output = new int[n];
    for (int i = 0; i < n; i++) {
        int value = arr[i];
        output[count[value]] = arr[i];
        count[value]++;  // next element with same value goes one position later
    }

    return output;
}
