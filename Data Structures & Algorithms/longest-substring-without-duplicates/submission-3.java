class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        if(s == null || s.length() == 0) return 0;

        Set<Character> set = new HashSet<>();
        int start=0, end=0, max=0;

        while(end < s.length()){
            char c = s.charAt(end);
            if(!set.contains(c)){
                set.add(c);
                end++;
                max = Math.max(end-start, max);
            }else{
                set.remove(s.charAt(start));
                start++;
            }
        }
        return max;
        
        
    }
}
