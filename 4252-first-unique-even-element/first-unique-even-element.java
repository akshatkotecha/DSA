class Solution {
    public int firstUniqueEven(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]%2==0){
                boolean ok=true;
                for(int j=0;j<n;j++){
                    if(nums[j]==nums[i] && i!=j) ok=false;
                }
                if(ok) return nums[i];
            }
        }
        return -1;
    }
}