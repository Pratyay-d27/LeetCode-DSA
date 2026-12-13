// Constant space complexity solution

class Solution {
    public String replaceDigits(String s) {
        String ans = "";
        for(int i = 0; i<s.length(); i++)
        {
            char ele = s.charAt(i);
            if(i % 2 == 0) // if even index 
            ans += ele;
            else 
            {
                char ch = s.charAt(i-1);
                ch = (char) (ch + (s.charAt(i)) - '0'); // calculating the next character
                ans += ch;
            }
        }
        return ans;
    }
}
