class Solution {
    public boolean isAnagram(String s, String t) {
       
       if(s==null || t ==null || s.length()==0 || t.length() == 0) return false;

        char[] sc = s.toCharArray();
        char [] st = t.toCharArray();

        Arrays.sort(sc);
        Arrays.sort(st);

        String newS = new String(sc);
        String newT = new String(st);

        return newS.equals(newT);
    }
}
