class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>(); // using linkedinhashmap so that it maintains insertion order 
        for(String ele: arr)
        {
            if(map.containsKey(ele) == false)
            map.put(ele, 1);
            else 
            map.put(ele, map.get(ele) +1);
        }
        int count = 0;
        for(var ele: map.entrySet())
        {
            String key = ele.getKey();
            int value = ele.getValue();
            if(value == 1)
            {
                count++;
                if(count == k)
                return key;
            }
        }
        return ""; // if k > (no of unique elements)
    }
}
