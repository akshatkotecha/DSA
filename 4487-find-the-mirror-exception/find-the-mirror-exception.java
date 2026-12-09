class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int num : nums) set.add(num);
        for(int num : set){
            int num1=0;
            int k=num;
            while(num>0){
                num1=10*num1+num%10;
                num/=10;
            }
            if(!set.contains(num1)) return k;
        }
        return -1;
    }
}