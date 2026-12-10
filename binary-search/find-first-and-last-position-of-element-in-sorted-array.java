class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f=-1;
        int l=-1;
        int s=0;
        int e=nums.length-1;
        int m=0;
        while(s<=e)
        {
            m=s+((e-s)/2);
            if(nums[m]==target)
            {
                f=m;
                e=m-1;
            }
            else if(nums[m]<target)
            {
                s=m+1;
            }        
            else
            {
                e=m-1;
            }
        }
        s=0;
        e=nums.length-1;
        while(s<=e)
        {
            m=s+((e-s)/2);
            if(nums[m]==target)
            {
                l=m;
                s=m+1;
            }
            else if(nums[m]<target)
            {
                s=m+1;
            }        
            else
            {
                e=m-1;
            }
        }
        return new int []{f,l};
    }
    
}