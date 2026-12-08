class Solution {
    public int longestContinuousSubstring(String s) {
        int ans=1;
        int len=1;
        for(int i=0;i<s.length()-1;i++){
            char ch1=s.charAt(i);
            char ch2=s.charAt(i+1);
            if(ch1==ch2-1){
                len++;
                ans=Math.max(ans,len);
            }
            else len=1;
        }
        return ans;
    }
}