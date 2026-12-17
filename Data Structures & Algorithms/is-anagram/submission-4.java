class Solution {
    public boolean isAnagram(String s, String t) {

      if(s == null || t==null || t.length() == 0 || s.length() == 0) return false;

      char[] c = s.toCharArray();
      Arrays.sort(c);
      String newS = new String(c);

      c = t.toCharArray();
      Arrays.sort(c);
      String newT = new String(c);

      return newS.equalsIgnoreCase(newT); 
      
    }
}
