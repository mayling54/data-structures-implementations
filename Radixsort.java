private static int getDigit(int number, int position) {
    // For base 10
    for (int i = 0; i < position; i++) {
        number /= 10;
    }
    return number % 10;
}

// Sort array by digit at given position
// radix is the base (e.g., 10 for decimal)
private static void countingSortByDigit(int[] arr, int position, int radix) {
    int n = arr.length;
    int[] output = new int[n];
    int[] count = new int[radix];  // count array for digits 0 to radix-1

    // Step 1: Count occurrences of each digit
    for (int i = 0; i < n; i++) {
        int digit = getDigit(arr[i], position, radix);
        count[digit]++;
    }

    // Step 2: Convert to cumulative counts (starting positions)
    int total = 0;
    for (int d = 0; d < radix; d++) {
        int oldCount = count[d];
        count[d] = total;
        total += oldCount;
    }

    // Step 3: Build output array (stable: process left to right)
    for (int i = 0; i < n; i++) {
        int digit = getDigit(arr[i], position, radix);
        output[count[digit]] = arr[i];
        count[digit]++;
    }

    // Copy output back to arr
    System.arraycopy(output, 0, arr, 0, n);
}

public static void radixSort(int[] arr) {
    if (arr.length == 0) return;

    // Find the maximum number to determine number of digits
    int max = arr[0];
    for (int num : arr) {
        if (num > max) max = num;
    }

    // Count digits in max
    int numDigits = 0;
    int temp = max;
    while (temp > 0) {
        numDigits++;
        temp /= 10;
    }
    if (numDigits == 0) numDigits = 1;  // handle max = 0

    // Sort by each digit, from least significant to most significant
    int radix = 10;  // decimal
    for (int position = 0; position < numDigits; position++) {
        countingSortByDigit(arr, position, radix);
    }
}
//Total time = d passes × O(n + k) per pass = O(d(n + k))
/*
For example, sorting 1,000 three-digit decimal numbers:

n = 1,000
d = 3
k = 10 (decimal digits 0-9)
*/

/*
The time complexity O(d(n + k)) becomes O(n) when:

d is a constant: The number of digits doesn't grow with n
k is O(n): The radix is at most proportional to n
*/
//So radix sort beats O(n lg n) sorts when the number of digits is less than lg n.
//Space complexity O(n+k)