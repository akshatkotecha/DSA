class Solution {
    public int maximumDifference(int[] nums) {
        int ans=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[j]>nums[i]){
                    ans=Math.max(ans,nums[j]-nums[i]);
                }
            }
        }
        return Math.max(-1,ans);
    }
}