class Solution {
    public int scheduleCourse(int[][] courses) {
        Arrays.sort(courses,(a,b)->a[1]-b[1]);
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        int ans=0;
        for(int c [] : courses){
            ans+=c[0];
            pq.add(c[0]);
            if(ans>c[1]) ans-=pq.poll();
        }
        return pq.size();
    } 
}