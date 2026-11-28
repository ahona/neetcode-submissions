class Solution {

	public static int characterReplacement(String s, int k) {
        if (s == null || s.isEmpty()) return 0;
        if (s.length() == 1) return 1;

        int[] count = new int[26];
        int maxFreq = 0 , ans =0, start=0;
        
        for(int end=0; end<s.length(); end++){

            count[s.charAt(end) - 'A']++;
            maxFreq = Math.max(maxFreq, count[s.charAt(end) - 'A']);

            while(((end-start+1) -  maxFreq) > k){
                count[s.charAt(start) - 'A']--;
                start++;
            }

            ans = Math.max(ans, end-start+1);

        }

        return ans;

    }
}   
