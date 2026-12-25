class Solution {
    public boolean checkInclusion(String s1, String s2) {

         if (s1 == null || s2 == null || s1.length() == 0 || s2.length() == 0) return false;
         if(s2.length()<s1.length()) return false;
        int[] s1FreqArr = new int[26];
        int[] s2FreqArr = new int[26];
        int windowSize = s1.length();

        for (int i = 0; i < s1.length(); i++) {
            s1FreqArr[s1.charAt(i) - 'a']++;
        }

        for (int i = 0; i < windowSize; i++) {
            s2FreqArr[s2.charAt(i) - 'a']++;
        }
        if(Arrays.equals(s1FreqArr, s2FreqArr)) return true;


        for (int end = windowSize; end < s2.length(); end++) {
            char c = s2.charAt(end);
            s2FreqArr[c - 'a']++;
            s2FreqArr[s2.charAt(end - windowSize) - 'a']--;

            if(Arrays.equals(s1FreqArr, s2FreqArr)) return true;
        }
        return false;
    }
}
