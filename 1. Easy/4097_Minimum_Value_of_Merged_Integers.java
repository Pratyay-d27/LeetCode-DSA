class Solution {
    public int minMergedInteger(int[] nums) {
        int i = 0, j = 1;
        int min = Integer.MAX_VALUE;
        while( j < nums.length)
        {
            int ele1 = nums[i], ele2 = nums[j];
            String concat = String.valueOf(ele1) + String.valueOf(ele2);
            min = Math.min(min, Integer.valueOf(concat));
            i += 2;
            j += 2;
        }
        return min;
    }
}
