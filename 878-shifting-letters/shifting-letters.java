class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        int n=s.length();
        long a[]=new long[n];
        long total=0;
        for(int i=n-1;i>=0;i--){
            total+=shifts[i];
            a[i]=total;
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int ch=s.charAt(i)-'a';
            char sh=(char)(((ch+a[i])%26)+'a');
            sb.append(sh);
        }
        return sb.toString();
    }
}