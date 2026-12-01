class Solution {
    public int[] searchRange(int[] nums, int target) {
        int [] ans=new int[2];
        ans[0]=firstOccur(nums,target);
        ans[1]=lastOccur(nums,target);
        return ans;
    }
    int firstOccur(int [] nums,int t){
        int l=0,r=nums.length-1;
        int ans=-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if(nums[m]==t)
            {
                ans=m;
                r=m-1;
            }
            else if(nums[m]<t){
                l=m+1;
            }
            else{
                r=m-1;
            }
        }
        return ans;
    }
    int lastOccur(int [] nums,int t){
        int l=0,r=nums.length-1;
        int ans=-1;
        while(l<=r){
            int m=l+(r-l)/2;
            if(nums[m]==t){
                ans=m;
                l=m+1;
            }
            else if(nums[m]<t){
                l=m+1;
            }
            else{
                r=m-1;
            }
        }
        return ans;
    }
}