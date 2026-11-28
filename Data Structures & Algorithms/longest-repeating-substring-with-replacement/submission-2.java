class Solution {

	public static int characterReplacement(String s, int k) {


         int start = 0;
        int maxFreq = 0;
        int maxLen = 0;

        int[] freq = new int[26];

        for (int end = 0; end < s.length(); end++) {

            freq[s.charAt(end) - 'A']++;

            maxFreq = Math.max(maxFreq,
                    freq[s.charAt(end) - 'A']);

            // shrink window if invalid
            while ((end - start + 1) - maxFreq > k) {

                freq[s.charAt(start) - 'A']--;
                start++;
            }

            maxLen = Math.max(maxLen,
                    end - start + 1);
        }

        return maxLen;
    }
}   
