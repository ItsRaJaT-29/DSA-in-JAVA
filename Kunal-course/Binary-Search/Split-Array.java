public class SplitArray {
    public int splitArray(int[] nums, int k) {
        int start = 0;
        int end = 0;

        for (int i = 0; i < nums.length; i++) {
            start = Math.max(start, nums[i]); // Max single element (lower bound)
            end += nums[i];                   // Sum of all elements (upper bound)
        }

        // Binary search on the answer space
        while (start < end) {
            int mid = start + (end - start) / 2;

            // Calculate how many pieces we can divide nums into with max sum = mid
            int sum = 0;
            int pieces = 1;
            for (int num : nums) {
                if (sum + num > mid) {
                    // Cannot add num to current subarray, start a new one
                    sum = num;
                    pieces++;
                } else {
                    sum += num;
                }
            }

            if (pieces > k) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }

        return end; // Here start == end
    }

    public static void main(String[] args) {
        SplitArray solver = new SplitArray();
        int[] nums = {7, 2, 5, 10, 8};
        int k = 2;
        System.out.println(solver.splitArray(nums, k)); // Output: 18
    }
}
