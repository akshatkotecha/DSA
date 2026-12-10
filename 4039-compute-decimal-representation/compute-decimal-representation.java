class Solution {
    public int[] decimalRepresentation(int n) {
        List<Integer> list=new ArrayList<>();
        int temp=1;
        while(n>0){
            int rem=n%10;
            if(rem!=0) list.add(rem*temp);
            n/=10;
            temp*=10;
        }
        Collections.sort(list,Collections.reverseOrder());
        int ans[]=new int[list.size()];
        int idx=0;
        for(int num : list){
            ans[idx++]=num;
        }
        return ans;
    }
}