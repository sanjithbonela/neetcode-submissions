class Solution {
    public boolean validPalindrome(String s) {
        var n = s.length();
        var idx = -1;

        for(int i=0; i<n; i++) {
            if(s.charAt(i) != s.charAt(n-i-1)) {
                idx = i;
                break;
            }
        }
        if(idx==-1) return true;

        return helper(s, idx, n-idx-2) || helper(s, idx+1, n-idx-1);
    }

    private boolean helper(String s, int sIdx, int eIdx) {
        if(sIdx > eIdx) return true;

        while(sIdx<eIdx) {
            if(s.charAt(sIdx) != s.charAt(eIdx)) return false;
            sIdx++;
            eIdx--;
        }

        return true;
    }
}