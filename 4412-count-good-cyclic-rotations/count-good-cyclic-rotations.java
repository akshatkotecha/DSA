class Solution {
    public int countGoodRotations(int[] nums) {
        int n=nums.length;
        int ans=0;
        long total=0;
        long sum=0;
        for(int num : nums) total+=num;
        for(int i=0;i<n/2;i++){
            sum+=nums[i];
        }
        if(2*sum>total) ans++;
        for(int i=0;i<n-1;i++){
            sum-=nums[i];
            sum+=nums[(n/2+i)%n];
            if(2*sum>total) ans++; 
        }
        return ans;
    }
}