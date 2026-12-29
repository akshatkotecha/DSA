class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set =new HashSet<>();
        for(int num : nums) set.add(num);
        int n=nums.length;
        int ans=1;
        for(int num : set){
           // int num=nums[i];
            if(!set.contains(num-1)){
                int max=1;
                while(set.contains(num)){
                    num+=1;
                    max+=1;
                }
                ans=Math.max(ans,max);
            }
        }
        return ans-1;
    }
}