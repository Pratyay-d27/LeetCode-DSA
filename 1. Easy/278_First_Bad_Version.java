//Binary Search Solution

/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i = 1, j = n;
        //run binary seach on i to j
        while(i <= j)
        {
            if(i == j)
            return i;

            int mid = i + (j - i) / 2;
            
            boolean bool = isBadVersion(mid);
            if(bool == false)
            {
                i = mid+1;
            }
            else
            {
                if(isBadVersion(mid-1) == false)
                return mid;
                else 
                j = mid-1;
            }
        }
        return -1;
    }
}
