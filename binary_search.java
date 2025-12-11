//private helper for binary search
private int binarySearch(T elem){
    int left = 0;
    int right = numElement - 1;
    while(left<=right){
        int mid = (left+right)/2;
        int cmp = data[mid].compareTo(elem);
        if(cmp==0)return mid;
        if(cmp>0){
            right = mid - 1;
        }else{
            left = mid + 1;
        } 
    }
    return -(left+1);  //return negative insertion position
}
private void grow(){
    int newcap = data.length*2;
    T[] newData = (T[]) new Comparable[newcap];
    for(int i = 0; i < data.length; i++){
        newData[i] = data[i]; //copy over
    }
    data = newData;
    capacity = newcap; //or use data.length all the time without the capacity
}

public boolean binaryInsert(T elem) {
    int pos = binarySearch(elem);
    if(pos>=0)return false; //elem already exist
    int idx = -(pos+1);
    if(numElement==capacity)grow();
    for(int i = numElement; i > idx; i--){
        data[i]=data[i-1];
    }
    data[idx]=elem;
    numElement++;
    return true;
}

public boolean binaryRemove(T elem){
    int pos = binarySearch(elem);
    if(pos<0)return false;
    for(int i = pos; i<numElement-1; i++){
        data[i]=data[i+1];
    }
    numElement--;
    return true;
}

@Override
public boolean has(T element) {
    return binarySearch(element) >= 0;
}

//recursive binary search
public static int binarySearchRecursive(int[] arr, int target) {
    return binarySearchHelper(arr, target, 0, arr.length - 1);
}

private static int binarySearchHelper(int[] arr, int target, int left, int right) {
    // Base case 1: Empty segment - target not found
    if (left > right) {
        return -1;
    }

    // Calculate middle index
    int mid = left + (right - left) / 2;

    // Base case 2: Found the target at middle
    if (arr[mid] == target) {
        return mid;
    }

    // Recursive case 1: Target is in left half
    if (target < arr[mid]) {
        return binarySearchHelper(arr, target, left, mid - 1);
    }

    // Recursive case 2: Target is in right half
    return binarySearchHelper(arr, target, mid + 1, right);
}

