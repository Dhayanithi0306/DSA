class Solution {
    public int maximumCount(int[] nums) {

        int low = 0;
        int high = nums.length - 1;

        // Count negative numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] < 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        int negative = low;

        low = 0;
        high = nums.length - 1;

        // Count positive numbers
        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] <= 0)
                low = mid + 1;
            else
                high = mid - 1;
        }

        int positive = nums.length - low;

        return Math.max(negative, positive);
    }
}