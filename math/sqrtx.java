class Solution {
    public int mySqrt(int x) {
        int s = 0;
        int e = x;
        int m;
        while(s<=e)
        {
            m = s+((e-s)/2);
            if((long)m*m == x)
            {
                return m;
            }
            else if ((long)m*m < x && x < (long)(m+1)*(m+1))
            {
                return m;
            }
            else if ((long)m*m < x)
            {
                s = m+1;
            }
            else if( (long)m * m > x)
            {
                e = m-1;
            }
        }
        return 0;
    }
}