class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for(char ele: s.toCharArray())
        {
            freq[ele - 'a']++;
        }
        int unique = 0;
        for(int ele: freq)
        {
            if(ele > 0)
            unique++;
        }

        //best case 
        if(unique <= k)
        return 0;

        int extra = unique - k;
        Arrays.sort(freq);
        int i = 0, cost = 0;
        while(extra >= 0)
        {
            if(freq[i] == 0)
            {
                i++;
                continue;
            }
            cost += freq[i];
            i++;
            extra--;
            if(extra == 0)
            break;
        }
        return cost;
    }
}
