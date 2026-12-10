class Solution {
    public int numSplits(String s) {
        HashSet<Character> set =new HashSet<>();
        int n=s.length();
        int pre[]=new int[n];
        int suf[]=new int[n];
        for(int i=0;i<n;i++){
            set.add(s.charAt(i));
            pre[i]=set.size();
        }
        set.clear();
        for(int i=n-1;i>=0;i--){
            set.add(s.charAt(i));
            suf[i]=set.size();
        }
        int ans=0;
        for(int i=0;i<n-1;i++){
            if(pre[i]==suf[i+1]) ans++;
        }
        return ans;
    }
}