class Solution {
    public boolean possible(int[] arr , int day , int k , int m){
        int tot_bou = 0;
        int cnt=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] <=day){
                cnt++;
            }
            else{
                tot_bou+=(cnt/k);
                cnt = 0;
            }
        }
        tot_bou+=(cnt/k);
        return tot_bou >= m;
    }
    public int minDays(int[] bloomDay, int m, int k) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int ans = -1;
        for(int i=0;i<bloomDay.length;i++){
            low = Math.min(low,bloomDay[i]);
            high = Math.max(high,bloomDay[i]);
        } 
        while(low<=high){
            int mid = low + (high-low) / 2;
            if(possible(bloomDay , mid, k , m) == true){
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