class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int ans=0;
        numChildren++;
        while(numAdults>=4 && numChildren>=8){
            numAdults-=4;
            numChildren-=8;
            if(numChildren==0) return ans;
            ans+=5;
        }
        if(numChildren<8) return ans;
        else{
            numChildren-=(12-numAdults);
            if(numChildren<=0) return ans;
            ans+=5;
            return ans+((numChildren-1)/12)*5;
        }
    }
}