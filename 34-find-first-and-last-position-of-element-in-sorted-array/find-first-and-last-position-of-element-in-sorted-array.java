class Solution {
    // we can also solve this using lower and upper bound
    public int firstOccur(int[] arr , int tar){
        int low = 0;
        int high = arr.length - 1;
        int first = -1;
        while(low <= high){
            int mid = low + (high - low) /2;
            if(arr[mid] == tar) {
                first = mid;
                high = mid-1;
            }
            else if(arr[mid] < tar) low = mid+1;
            else high = mid-1;
        }
        return first;
    }
    public int lastOccur(int[] arr , int tar){
        int low = 0;
        int high = arr.length - 1;
        int last = -1;
        while(low <= high){
            int mid = low + (high-low)/2;
            if(arr[mid] == tar){
                last = mid;
                low = mid + 1;
            }
            else if(arr[mid] < tar) 
                low = mid + 1;
            else 
                high = mid - 1;
        }
        return last;
    }
    public int[] searchRange(int[] nums, int tar) {
        return new int[]{
            firstOccur(nums,tar),lastOccur(nums,tar)
        };
    }
}