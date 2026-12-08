class Solution {
    public int passThePillow(int n, int k) {
        int c=0;
        while(true){
            for(int i=1;i<=n-1;i++){
                c++;
                if(c==k) return i+1;
            }
            for(int i=n-2;i>=0;i--){
                c++;
                if(c==k) return i+1;
            }
        }
    }
}