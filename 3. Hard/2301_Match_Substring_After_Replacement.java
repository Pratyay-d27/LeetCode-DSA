// Optimal + Brute Force Solution

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for(char ele[]: mappings)
        {
            if(map.containsKey(ele[0]) == false)
            {
                HashSet<Character> set = new HashSet<>();
                set.add(ele[1]);
                map.put(ele[0], set);
            }
            else 
            {
                HashSet<Character> set = map.get(ele[0]);
                set.add(ele[1]);
                map.put(ele[0], set);
            }
        }

        int n = s.length(), m = sub.length();
        for(int i = 0; i<= n - m; i++)
        {
            //substring is from i to i+m
            boolean check = false;
            for(int j = 0; j<m; j++)
            {
                //now check s.charAt(i+j) and sub.charAt(j)
                if(s.charAt(i+j) == sub.charAt(j))
                {
                    check = true;
                }
                else
                {
                    if(map.containsKey(sub.charAt(j)) == false)
                    {
                        check = false;
                        break;
                    }

                    HashSet<Character> set = map.get(sub.charAt(j));
                    if(set.contains(s.charAt(i+j)) == true)
                    check = true;
                    else 
                    {
                        check = false;
                        break;
                    }
                }
            }
            if(check)
            return true;
        }
        return false;
    }
}
