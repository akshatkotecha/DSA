class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long a[]=new long[nums.length];
        Arrays.sort(nums);
        a[0]=nums[0];
        int n=nums.length;
        for(int i=1;i<n;i++){
            a[i]=a[i-1]+nums[i];
        }
        boolean ok=false;
        int idx=-1;
        for(int i=0;i<n;i++){
            if(a[i]==k){
                ok=true;
                idx=i;
            }
        }
        if(a[n-1]==k) return new int[]{};
        if(!ok) return nums;
        if(nums[0]==nums[n-1] && ok) return new int[]{};
        int i=idx+1;
        while(i<n && nums[idx]==nums[i]) i++;
        if(i==n){
            i=idx+1;
            idx=0;
        }
        if(i<n){
            int temp=nums[i];
            nums[i]=nums[idx];
            nums[idx]=temp;
        }
        return nums;
    }
}