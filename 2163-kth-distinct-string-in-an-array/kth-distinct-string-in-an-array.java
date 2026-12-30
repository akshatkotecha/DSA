class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list=new ArrayList<>();
        Map<String,Integer> map=new HashMap<>();
        for(String s : arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(int i=0;i<arr.length;i++){
            if(map.get(arr[i])==1) list.add(arr[i]);
        }
        if(list.size()<k) return "";
        else return list.get(k-1);
    }
}