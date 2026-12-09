class Solution {
    public int evalRPN(String[] tokens) {
        Stack<String> stk = new Stack<>();

        for(var token : tokens) {
            if(token.equals("+")) {
                var a = Integer.valueOf(stk.pop());
                var b = Integer.valueOf(stk.pop());
                stk.add(String.valueOf(a+b));
            } else if(token.equals("-")) {
                var a = Integer.valueOf(stk.pop());
                var b = Integer.valueOf(stk.pop());
                stk.add(String.valueOf(b-a));
            } else if(token.equals("*")) {
                var a = Integer.valueOf(stk.pop());
                var b = Integer.valueOf(stk.pop());
                stk.add(String.valueOf(a*b));
            } else if(token.equals("/")) {
                var a = Integer.valueOf(stk.pop());
                var b = Integer.valueOf(stk.pop());
                stk.add(String.valueOf(b/a));
            } else stk.add(token);
        }

        return Integer.valueOf(stk.pop());
    }
}
