class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> map = new HashMap<>();
        for(int i=0; i<strs.length; i++){
            char[] cList = strs[i].toCharArray();
            Arrays.sort(cList);
            String newS = new String(cList);

            map.computeIfAbsent(newS, k -> new ArrayList<>()).add(strs[i]);
        }

        return new ArrayList<>(map.values());
    }
}
