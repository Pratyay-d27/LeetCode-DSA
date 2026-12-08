class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefix[] = new long[n];
        long suffix[] = new long[n];
        for(int i = 0; i<n; i++)
        {
            prefix[i] = suffix[i] = nums[i];
        }
        
        // calculating prefix sum
        for(int i = 1; i<n; i++)
        {
            prefix[i] += prefix[i-1];
        }
        // doing avg of prefix sum
        for(int i = 1; i<n; i++)
        prefix[i] = prefix[i] / (i+1);

        // now doing suffix sum
        for(int i = n-2; i>= 0; i--)
        {
            suffix[i] += suffix[i+1];
        }
        //now doint suffix avg
        for(int i = 1; i<n; i++)
        suffix[i] /= (n-i);

        long min = Integer.MAX_VALUE, index = -1;
        for(int i = 0; i<n; i++)
        {
            long avg;
            if(i == n-1)
            avg = prefix[i];
            else 
            avg = Math.abs(prefix[i] - suffix[i+1]);

            if(avg < min)
            {
                min = avg;
                index = i;
            }
        }
        
        return (int) index;
    }
}
