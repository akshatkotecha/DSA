class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        StringBuilder sb=new StringBuilder();
        for(char c : s.toCharArray()){
            if(st.isEmpty()) st.push(c);
            else{
                    int diff=Math.abs(st.peek()-c);
                    if((diff==1) || (diff==25)) st.pop();
                    else st.push(c);
            }
        }
        for(char c : st) sb.append(c);
        return sb.toString();
    }
}