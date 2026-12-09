class Solution {
    public List<String> generateParenthesis(int n) {
        var res = new ArrayList<String>();
        backtrack(0, 0, n, new Stack<Character>(), res);
        return res;
    }

    private void backtrack(int open, int closed, int n, Stack<Character> stk, List<String> res) {
        if(open == closed && open == n) {
            var stb = new StringBuilder();
            for(char c : stk) {
                stb.append(c);
            }
            res.add(stb.toString());
            return;
        }

        if(open<n) {
            stk.push('(');
            backtrack(open+1, closed, n, stk, res);
            stk.pop();
        }
        if(closed<open) {
            stk.push(')');
            backtrack(open, closed+1, n, stk, res);
            stk.pop();
        }
    }
}
