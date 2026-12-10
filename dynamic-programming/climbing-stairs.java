class Solution {
    public int climbStairs(int n) {
        int x=1;
        int y=1;
        int a = 0;

        if(n==1)
        {
            return 1;
        }
        for(int i=2;i<=n ;i++)
        {
            a=x+y;
            x=y;
            y=a;
        }
        return a;
    }
}