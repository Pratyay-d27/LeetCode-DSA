class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i<nums.length; i++)
        {
            map.put(nums[i], i);
        }
        
        for(int i = 0; i<operations.length; i++)
        {
            int number = operations[i][0], replace = operations[i][1];
            map.put(replace, map.get(number));
            map.remove(number);
        }
        for(var ele: map.entrySet())
        {
            int key = ele.getKey();
            int value = ele.getValue();
            nums[value] = key;
        }
        return nums;
    }
}
