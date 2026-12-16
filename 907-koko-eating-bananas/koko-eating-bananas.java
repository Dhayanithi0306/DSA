class Solution {
    public long f(int[] arr , int div){
        long sum = 0;
        for(int i=0;i<arr.length;i++){
            int temp = (arr[i] + div - 1 ) /div;
            sum+=temp;
        }
        return sum;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = Integer.MIN_VALUE;
        int ans = 0;
        for(int i=0;i<piles.length;i++){
            high = Math.max(high,piles[i]);
        }
        while(low<=high){
            int mid = low + (high-low)/2;
            if(f(piles,mid) <= h){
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