class Solution {
    public int sumOfEncryptedInt(int[] nums) {
        int ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int max=0;
            int num=nums[i];
            int c=0;
            while(num>0){
                c++;
                max=Math.max(max,num%10);
                num/=10;
            }
            for(int j=0;j<c;j++){
                ans+=(int)Math.pow(10,j)*max;
            }
        }
        return ans;
    }
}