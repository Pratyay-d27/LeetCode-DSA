// Optimized Brute Force Approach  
 
class Solution { 
    public boolean isPrefixString(String s, String[] words) {
        int k = 0;
        for(String ele: words)
        {
            for(int j = 0; j<ele.length(); j++)
            {
                if(ele.charAt(j) == s.charAt(k))
                {
                    k++;
                }
                else 
                return false;

                if(k == s.length() && j == ele.length()-1)
                return true;   
                else if(k == s.length() && j != ele.length()-1)
                return false;
            }
        }
        return false;
    }
}
