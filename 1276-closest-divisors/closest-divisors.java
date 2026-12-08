class Solution {
    public int[] closestDivisors(int num) {
        int ans[]=new int[2];
        int min=Integer.MAX_VALUE;
        for(int i=num+1;i<=num+2;i++){
            for(int j=1;j*j<=i;j++){
                if(i%j==0){
                    int a=j;
                    int b=i/j;
                    int diff=Math.abs(a-b);
                    if(diff<min){
                        min=diff;
                        ans[0]=a;
                        ans[1]=b;
                    }
                }
            }
        }
        return ans;
    }
}