class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder stb = new StringBuilder();
        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch) || Character.isAlphabetic(ch)) {
                stb.append(Character.toLowerCase(ch));
            }
        }

        int i=0;
        int j=stb.length()-1;
        while(i<j) {
            if(stb.charAt(i) != stb.charAt(j)) return false;
            i++;
            j--;
        }

        return true;
    }
}
