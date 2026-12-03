class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int l=0,r=0;
        for(int w : weights){
            l=Math.max(l,w);
            r+=w;
        }
        int ans=r;
        while(l<=r){
            int m=l+(r-l)/2;
            int day=1;
            int curr=0;
            for(int w : weights){
                if(curr+w>m){
                    day++;
                    curr=w;
                }
                else{
                    curr+=w;
                }
            }
            if(day<=days){
                ans=m;
                r=m-1;
            }
            else{
                l=m+1;
            }
        }
        return ans;
    }
}