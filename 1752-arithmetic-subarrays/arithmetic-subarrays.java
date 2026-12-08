class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> list=new ArrayList<>();
        int n=nums.length;
        int m=l.length;
        for(int i=0;i<m;i++){
            int left=l[i];
            int right=r[i];
            List<Integer> list1=new ArrayList<>();
            for(int j=left;j<=right;j++){
                list1.add(nums[j]);
            }
            Collections.sort(list1);
            if(list1.size()<3){
                list.add(true);
            } 
            else{
                int diff=list1.get(1)-list1.get(0);
                boolean ok=true;
                for(int k=1;k<list1.size();k++){
                    if(list1.get(k)-list1.get(k-1)!=diff) ok=false;
                }
                if(ok) list.add(true);
                else list.add(false);
            }
        }
        return list;
    }
}