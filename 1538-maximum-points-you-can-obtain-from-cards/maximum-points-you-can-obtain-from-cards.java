class Solution {
    public int maxScore(int[] card, int k) {
        int sum = 0;
        for(int i=0;i<k;i++){
            sum+=card[i];
        }
        int mxsum = sum;
        int temp=k-1;    
        for(int i=card.length - 1;i>=card.length-k;i--){
            sum-=card[temp--];
            sum+=card[i];
            mxsum = Math.max(sum,mxsum);
        }
        return mxsum;
    }
}