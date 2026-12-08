class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int l=0,r=(int)1e9;
        int ans=-1;
        while(l<=r){
            int mid=l+(r-l)/2;
            int c=0,b=0;
            for(int i=0;i<bloomDay.length;i++){
                if(bloomDay[i]<=mid){
                    c++;
                    if(c>=k){
                        b++;
                        c=0;
                    }
                }
                else{
                    c=0;
                }
            }
            if(b>=m){
                ans=mid;
                r=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return ans;
    }
}