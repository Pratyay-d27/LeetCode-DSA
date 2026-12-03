class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int ele: nums)
        set.add(ele);

        for(int ele: set)
        {
            if(set.contains(reverse(ele)) == false)
            return ele;
        }
        return -1;
    }

    int reverse(int n)
    {
        int rev = 0;
        while(n > 0)
        {
            int d = n % 10;
            rev = rev * 10 + d;
            n = n/10;
        }
        return rev;
    }
}
