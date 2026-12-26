class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[] = new int[102]; // approach using frequency array
        for(int ele: bulbs)
        freq[ele]++;

        //if even = off, 0dd = on
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i<freq.length; i++)
        {
            if(freq[i] == 0)
            continue;
            if(freq[i] % 2 != 0)
            list.add(i);
        }
        return list;
    }
}
