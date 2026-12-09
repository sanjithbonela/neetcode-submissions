class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character, Integer> sMap = new HashMap<>();
        Map<Character, Integer> tMap = new HashMap<>();

        for(char ch : s.toCharArray()) {
            sMap.put(ch, sMap.getOrDefault(ch, 0) + 1);
        }

        for(char ch : t.toCharArray()) {
            tMap.put(ch, tMap.getOrDefault(ch, 0) + 1);
        }

        var sLen = sMap.size();
        var tLen = tMap.size();

        if(sLen != tLen) return false;

        for(Map.Entry<Character, Integer> e : sMap.entrySet()) {
            var key = e.getKey();
            var sValue = e.getValue();

            var tValue = tMap.getOrDefault(key, 0);

            if(!sValue.equals(tValue)) return false;
        }

        return true;
    }
}
