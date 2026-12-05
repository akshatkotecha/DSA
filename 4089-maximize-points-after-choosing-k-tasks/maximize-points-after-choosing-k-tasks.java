class Solution {
    public long maxPoints(int[] technique1, int[] technique2, int k) {
        long ans=0;
        for(int num : technique1) ans+=num;
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<technique1.length;i++){
            pq.add(technique2[i]-technique1[i]);
        }
        int c=0;
        int n=technique1.length;
        while(c<n-k){
            int num=pq.poll();
            if(num<0) break;
            ans+=num;
            c++;
        }
        return ans;
    }
}