class Solution {
    public int numTimesAllBlue(int[] flips) {
        int max=flips[0];
        int ans=0;
        for(int i=0;i<flips.length;i++){
            if(flips[i]>max) max=flips[i];
            if(max==i+1) ans++;
        }
        return ans;
    }
}