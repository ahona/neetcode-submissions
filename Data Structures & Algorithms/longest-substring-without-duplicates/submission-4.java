class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        if (s == null || s.length() == 0) return 0;

        int start = 0, end = 0, max = 0;
        Set<Character> set = new HashSet<>();

        while (end < s.length()) {
            char c = s.charAt(end);
            if (!set.contains(c)) {
                set.add(c);
                end++;
                max = Math.max(max, end - start); //end is already incremented so no need of +1
            } else {
                set.remove(s.charAt(start));
                start++;
            }
        }
        return max;
        
    }
}

