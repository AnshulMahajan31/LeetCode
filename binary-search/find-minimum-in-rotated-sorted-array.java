class Solution {
    public int findMin(int[] nums) {
        int e = nums.length - 1;
        int m;
        int s = 0;
        while(s<=e)
        {
            m = (s+e)/2;
            if(s==e)
            {
                return nums[m];
            }
            else if(nums[m]>nums[e])
            {
                s=m+1;
            }
            else
            {
                e=m;
            }
        }
        return 0;
    }
}