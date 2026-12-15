class Solution {
    public boolean search(int[] nums, int tar) {
        int low = 0;
        int high = nums.length - 1;
        while(low <= high){
            int mid = low + (high - low) / 2;
            if(nums[mid] == tar) return true;
            if(nums[low] == nums[mid] && nums[mid]==nums[high]){
                low = low+1;
                high = high-1;
                continue;
            } 
            if(nums[low] <= nums[mid]){
                if(nums[low] <= tar && tar <= nums[mid]){
                    high = mid - 1;
                }
                else{
                    low = mid + 1;
                }
            }
            else{
                if(nums[mid] <= tar && tar <= nums[high]){
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        } 
        return false;
    }
}