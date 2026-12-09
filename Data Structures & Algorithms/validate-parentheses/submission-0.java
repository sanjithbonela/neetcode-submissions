class Solution {
    public boolean isValid(String s) {
        var stk = new Stack<Character>();

        for(char ch : s.toCharArray()) {
            if(!stk.isEmpty() && (ch==')' && stk.peek()=='(' || 
                ch==']' && stk.peek()=='[' || 
                ch=='}' && stk.peek()=='{')) stk.pop(); 
            else stk.add(ch);
        }

        return stk.isEmpty();

    }
}
