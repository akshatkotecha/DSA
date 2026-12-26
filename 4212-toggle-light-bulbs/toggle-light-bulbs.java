class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int a[]=new int[101];
        for(int num : bulbs) a[num]++;
        List<Integer> list=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(a[i]%2==1) list.add(i);
        }
        return list;
    }
}