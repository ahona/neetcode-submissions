class Solution {
    public int characterReplacement(String s, int k) {

        if(s == null || s.length() == 0) return 0;
        if(s.length() == 1) return 1;

        int start=0, window, maxFreq=0, maxLength=0;
        int[] freqArr = new int[26];

        for(int end=0; end<s.length(); end++){
            char c = s.charAt(end);

            window = end-start +1;
            freqArr[c-'A']++;
            maxFreq = Math.max(freqArr[c-'A'], maxFreq);

            while(window-maxFreq > k){
                freqArr[s.charAt(start)-'A']--;
                start++;
                window = end-start +1;
                maxFreq=0;
                for(int i=0; i<26;i++){
                    maxFreq = Math.max(freqArr[i],maxFreq);
                }
            }
            maxLength = Math.max(maxLength, end - start + 1);

        }
        return maxLength;
    }
}
