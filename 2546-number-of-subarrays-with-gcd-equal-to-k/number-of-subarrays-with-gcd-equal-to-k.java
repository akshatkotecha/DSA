class Solution {
    private int gcd(int a,int b){
        if(b==0) return a;
        else return gcd(b,a%b);
    }
    public int subarrayGCD(int[] nums, int k) {
        int ans=0;
        for(int i=0;i<nums.length;i++){
            int g=nums[i];
            for(int j=i;j<nums.length;j++){
                g=gcd(nums[j],g);
                if(g==k) ans++;
            }
        }
        return ans;
    }
}