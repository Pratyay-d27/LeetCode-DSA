class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for(char ele: s.toCharArray())
        {
            if(stack.empty())
            stack.push(ele);
            else if(stack.empty() == false )
            {
                char ch = stack.peek();
                if(Math.abs(ele - ch) == 1 || (ele == 'z' && ch == 'a') || (ele == 'a' && ch == 'z') )
                stack.pop();
                else
                 stack.push(ele);
            }
        }
        StringBuilder ans = new StringBuilder();
        while(stack.empty() == false )
        {
            char ch = stack.pop();
            ans.append(ch);
        }
        ans.reverse();
        return ans.toString();
    }
}
