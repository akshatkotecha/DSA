class Solution {
    public int secondHighest(String s) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(char ch : s.toCharArray()){
            if(ch<='9' && ch>='0') {
                if(!pq.contains((ch-'0'))) pq.add(ch-'0');
            }
        }
        if(pq.size()<2) return -1;
        else {
            pq.poll();
            return pq.poll();
        }
    }
}