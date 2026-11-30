class Solution {
    private List<String> ans=new ArrayList<>();
    public void backtrack(int idx,int n,int k,int cost,boolean prev,StringBuilder sb){
        if(cost>k) return;
        if(idx==n){
            ans.add(sb.toString());
            return;
        }
        sb.append('0');
        backtrack(idx+1,n,k,cost,false,sb);
        sb.deleteCharAt(sb.length()-1);
        if(!prev && cost+idx<=k){
            sb.append('1');
            backtrack(idx+1,n,k,cost+idx,true,sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> generateValidStrings(int n, int k) {
        backtrack(0,n,k,0,false,new StringBuilder());
        return ans;
    }
}