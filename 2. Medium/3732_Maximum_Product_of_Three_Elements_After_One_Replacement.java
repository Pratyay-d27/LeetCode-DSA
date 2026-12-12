class Solution {
    public long maxProduct(int[] nums) {
        int zero = 0;
        for(int i = 0; i<nums.length; i++)
        {
            if(nums[i] == 0)
            zero++;
            nums[i] = Math.abs(nums[i]);
        }
        Arrays.sort(nums);

        if(nums.length == 3 && zero >= 2)
        return 0;
        
        int n = nums.length;
        //when 1 element is zero
        return 1L * nums[n-1] * nums[n-2] * 100000; 
        
    }
}
