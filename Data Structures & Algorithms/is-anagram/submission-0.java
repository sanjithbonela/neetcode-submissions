class Solution {
    public boolean isAnagram(String s, String t) {
        int[] charArr1 = new int[26];
        for(char ch : s.toCharArray())
            charArr1[ch-'a']++;

        int[] charArr2 = new int[26];
        for(char ch : t.toCharArray())
            charArr2[ch-'a']++;

        for(int i=0; i<26; i++) {
            if(charArr1[i] != charArr2[i]) return false;
        }

        return true;
    }
}
