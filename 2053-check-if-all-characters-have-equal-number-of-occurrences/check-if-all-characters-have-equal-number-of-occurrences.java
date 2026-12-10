class Solution {
    public boolean areOccurrencesEqual(String s) {
        int a[]=new int[26];
        for(char ch : s.toCharArray()) a[ch-'a']++;
        int max=0;
        for(int num : a) max=Math.max(max,num);
        for(int num : a){
            if(num>0 && num!=max) return false;
        }
        return true;
    }
}