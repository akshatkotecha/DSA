class Solution {
    public boolean winnerOfGame(String s) {
        int n=s.length();
        if(n<3) return false;
        int a=0;
        int b=0;
        for(int i=1;i<n-1;i++){
            if(s.charAt(i)==s.charAt(i-1) && s.charAt(i)==s.charAt(i+1)){
                if(s.charAt(i)=='A') a++;
                else b++;
            }
        }
        return a>b;
    }
}