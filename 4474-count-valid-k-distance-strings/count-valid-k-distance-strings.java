class Solution {
    public int countValidStrings(int n, int k) {
        long mod=1000000007;
        long ans=1;
        for(int i=1;i<=k;i++) ans=(ans*26)%mod;
        for(int i=1;i<=n-k;i++) ans=(ans*25)%mod;
        return (int)ans;

    }
}