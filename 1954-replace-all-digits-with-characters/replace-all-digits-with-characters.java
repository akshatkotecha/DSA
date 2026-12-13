class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i+=2){
            sb.append(s.charAt(i-1));
            int c=s.charAt(i-1)-'a';
            int d=s.charAt(i)-'0';
            sb.append((char)('a'+c+d));
        }
        if(s.length()%2==1) sb.append(s.charAt(s.length()-1));
        return sb.toString();
    }
}