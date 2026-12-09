class Solution {
    public int lengthOfLongestSubstring(String s) {
        var set = new HashSet<Character>();
        int res = 0;
        int l = 0;
        int r = 0;

        for(char ch : s.toCharArray()) {
                while(set.contains(ch)) {
                    set.remove(s.charAt(l));
                    l++;
                }
                set.add(ch);
                res = Math.max(res, r-l+1);
                r++;
        }

        return res;
    }
}
