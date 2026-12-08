class Solution {
    public int numberOfChild(int n, int k) {
        int c=0;
        while(true){
            for(int i=1;i<=n-1;i++){
                c++;
                if(c==k) return i;
            }
            for(int i=n-2;i>=0;i--){
                c++;
                if(c==k) return i;
            }
        }
    }
}