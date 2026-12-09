class Solution {
    public String longestPalindrome(String s) {
        boolean[][] dp = new boolean[s.length()][s.length()];
        int max = Integer.MIN_VALUE;
        int start = 0;
        int end = 1;

        for(int i=0; i<s.length(); i++) dp[i][i] = true;
        for(int i=0; i<s.length()-1; i++) {
            if(s.charAt(i) == s.charAt(i+1)) {
                start = i;
                end = i+2;
                dp[i][i+1] = true;
            }
        }

        for(int diff = 2; diff<s.length(); diff++) {
            for(int i=0; i+diff<s.length(); i++) {
                var j = i+diff;
                if(s.charAt(i) == s.charAt(j) && dp[i+1][j-1]) {
                    dp[i][j] = true;
                    if(j-i+1 > max) {
                        start = i;
                        end = j+1;
                        max = j-i+1;
                    }
                }
            }
        }

        return s.substring(start, end);
    }
}
