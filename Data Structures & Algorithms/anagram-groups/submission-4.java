class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

      if(strs == null || strs.length == 0) return null;

      Map<String, List<String>> map = new HashMap<>();

      for(int i=0; i<strs.length; i++){
        char[]c = strs[i].toCharArray();
        Arrays.sort(c);
        String newS = new String(c);

        map.computeIfAbsent(newS, s -> new ArrayList<>()).add(strs[i]);
      }
       
       return new ArrayList<>(map.values());
    }
}
