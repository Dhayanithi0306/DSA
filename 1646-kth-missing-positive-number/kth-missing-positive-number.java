class Solution {
    public int findKthPositive(int[] arr, int k) {
        int idx = 0;
        int cnt = 0;
        for(int i=1; ;i++){
            if( idx < arr.length && arr[idx] == i ){
                idx++;
            }
            else{
                cnt++;
            }
            if(cnt==k){
                return i;
            }
        } 
    }
}