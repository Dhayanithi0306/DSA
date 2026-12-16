class Solution {
    public int f(int[] arr, int div){
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            int temp = (arr[i] + div - 1 )/ div;
            sum+=temp;
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = Integer.MIN_VALUE;
        int ans = 0;
        for(int i=0;i<nums.length;i++){
            high = Math.max(high,nums[i]);
        }
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(f(nums,mid) <= threshold){
                ans = mid;
                high = mid - 1;
            }
            else{
                low = mid + 1;
            }
        }
        return ans;
    }
}