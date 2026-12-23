class Solution {
    public long appealSum(String s) {
       long curr = 0;
       long ans=0;
       int[] last = new int[26];
       for(int i=0;i<s.length();i++){
        int pos = s.charAt(i) - 'a';
        curr += i+1 - last[pos];
        ans+=curr;
        last[pos] = i+1;
       } 
       return ans;
    }
}