public static void bucketSort(double[] arr) {
    int n = arr.length;
    if (n <= 1) return;

    // Step 1: Create n empty buckets
    List<List<Double>> buckets = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        buckets.add(new ArrayList<>());
    }

    // Step 2: Distribute elements into buckets
    for (double value : arr) {
        int bucketIndex = (int) (value * n);
        if (bucketIndex == n) bucketIndex = n - 1;
        buckets.get(bucketIndex).add(value);
    }

    // Step 3: Sort each bucket
    for (List<Double> bucket : buckets) {
        Collections.sort(bucket);
    }

    // Step 4: Concatenate buckets back into array
    int index = 0;
    for (List<Double> bucket : buckets) {
        for (double value : bucket) {
            arr[index++] = value;
        }
    }
}
//Best O(n)
//Worst O(n^2)
//space complexity O(n) bucket + element