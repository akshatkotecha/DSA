class Solution {
    public long maximumProduct(int[] nums, int m) {
        long max=nums[0];
        long min=nums[0];
        long ans=1L*nums[0]*nums[m-1];
        for(int i=m;i<nums.length;i++){
            max=Math.max(max,nums[i-m+1]);
            min=Math.min(min,nums[i-m+1]);
            ans=Math.max(ans,Math.max(max*nums[i],min*nums[i]));
        }
        return ans;
    }
}