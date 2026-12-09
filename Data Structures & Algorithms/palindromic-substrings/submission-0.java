class Solution {
    public int countSubstrings(String s) {
        boolean[][] dp = new boolean[s.length()][s.length()];
        int max = Integer.MIN_VALUE;
        int count = s.length();

        for(int i=0; i<s.length(); i++) dp[i][i] = true;
        for(int i=0; i<s.length()-1; i++) {
            if(s.charAt(i) == s.charAt(i+1)) {
                dp[i][i+1] = true;
                count++;
            }
        }

        for(int diff = 2; diff<s.length(); diff++) {
            for(int i=0; i+diff<s.length(); i++) {
                var j = i+diff;
                if(s.charAt(i) == s.charAt(j) && dp[i+1][j-1]) {
                    dp[i][j] = true;
                    count++;
                }
            }
        }

        return count;
    }
}
