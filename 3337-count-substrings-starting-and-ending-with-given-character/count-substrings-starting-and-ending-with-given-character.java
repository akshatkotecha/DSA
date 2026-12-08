class Solution {
    public long countSubstrings(String s, char c) {
       long ans=0;
       for(char ch : s.toCharArray()){
        if(ch==c) ans++;
       } 
       return (long)ans*(ans+1)/2;
    }
}