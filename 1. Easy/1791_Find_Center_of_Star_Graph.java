class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>(); // making adjacency list
        for(int ele[]: edges)
        {
            if(map.containsKey(ele[0]) == false)
            {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(ele[1]);
                map.put(ele[0], list);
            }
            else 
            {
                ArrayList<Integer> list = map.get(ele[0]);
                list.add(ele[1]);
                map.put(ele[0], list);
            }

            if(map.containsKey(ele[1]) == false)
            {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(ele[0]);
                map.put(ele[1], list);
            }
            else 
            {
                ArrayList<Integer> list = map.get(ele[1]);
                list.add(ele[0]);
                map.put(ele[1], list);
            }
        }
        for(var ele: map.entrySet())
        {
            ArrayList<Integer> list = ele.getValue();
            if(list.size() == edges.length) // star node is connected to all other nodes
            return ele.getKey();
        }
        return -1;
    }
}
