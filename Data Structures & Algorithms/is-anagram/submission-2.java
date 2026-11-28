class Solution {
    public boolean isAnagram(String s, String t) {
        if(s == null || t == null || s.length() == 0 || t.length() == 0) return false;

        char[] c = s.toCharArray();
        char[] e = t.toCharArray();

        Arrays.sort(c);
        Arrays.sort(e);

        String newS = new String(c);
        String newT = new String(e);

        return newS.equalsIgnoreCase(newT);
    }
}
