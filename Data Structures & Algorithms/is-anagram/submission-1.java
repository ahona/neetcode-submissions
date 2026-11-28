class Solution {
    public boolean isAnagram(String s, String t) {
        if(s == null || t == null || s.length() == 0 || t.length() == 0) return false;

        char[] sChar = s.toCharArray();
        Arrays.sort(sChar);
        String newS = new String(sChar);

        char[] tChar = t.toCharArray();
        Arrays.sort(tChar);
        String newT = new String(tChar);

        return newS.equals(newT);
    }
}
