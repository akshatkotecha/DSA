class Solution {
    public int[] decode(int[] encoded) {
        int n=encoded.length+1;
        int ans[]=new int [n];
        int xor=0;
        for(int i=1;i<=n;i++) xor^=i;
        int xor2=0;
        for(int i=1;i<encoded.length;i+=2) xor2^=encoded[i];
        ans[0]=xor^xor2;
        for(int i=0;i<encoded.length;i++){
            ans[i+1]=ans[i]^encoded[i];
        }
        return ans;
    }
}