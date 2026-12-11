class Solution {
    public int maxOperations(String s) {
        int c=0;
        int ans=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='1') c++;
            else{
                if(i==0 || s.charAt(i-1)=='1') ans+=c;
            }
        }
        return ans;
    }
}