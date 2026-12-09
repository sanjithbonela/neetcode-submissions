class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for(String s : strs) {
            var enc = encodeStr(s);

            var list = map.getOrDefault(enc, new ArrayList<>());
            list.add(s);
            map.put(enc, list);
        }

        for(Map.Entry<String, List<String>> e : map.entrySet()) {
            res.add(e.getValue());
        }

        return res;
    }

    private String encodeStr(String s) {
        int[] arr = new int[26];
        for(char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }
        return Arrays.toString(arr);
    }
}
