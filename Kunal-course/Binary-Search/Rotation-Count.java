public class Rotation_Count {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        System.out.println(countRotations(arr)); // Output: 4
    }

    static int countRotations(int[] arr) {
        int pivot = findPivot(arr);
        // If pivot is -1 (array is not rotated), -1 + 1 = 0 rotations
        return pivot + 1;
    }

    // Use this for non-duplicate arrays (finds the largest element's index)
    static int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: mid is the pivot (largest element)
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            // Case 2: mid - 1 is the pivot
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }
            // Case 3: Left side is unsorted, so pivot lies in the left half
            if (arr[mid] <= arr[start]) {
                end = mid - 1;
            }
            // Case 4: Left side is sorted, so pivot lies in the right half
            else {
                start = mid + 1;
            }
        }
        return -1;
    }

    // Use this for arrays with duplicate elements
    static int findPivotWithDuplicates(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // Case 1: mid is the pivot
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            // Case 2: mid - 1 is the pivot
            if (mid > start && arr[mid] < arr[mid - 1]) {
                return mid - 1;
            }

            // Case 3: elements at start, mid, and end are equal -> skip duplicates
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {
                // Check if start is pivot before incrementing
                if (start < end && arr[start] > arr[start + 1]) {
                    return start;
                }
                start++;

                // Check if end - 1 is pivot before decrementing
                if (end > start && arr[end] < arr[end - 1]) {
                    return end - 1;
                }
                end--;
            }
            // Case 4: left side is sorted, so pivot must be on the right
            else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
