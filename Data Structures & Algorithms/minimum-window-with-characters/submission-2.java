class Solution {
    public String minWindow(String s, String t) {
        {

    if (s == null || t == null ||
        s.length() == 0 || t.length() == 0 ||
        t.length() > s.length()) {
        return "";
    }

    int start = 0, end = 0;
    int formed = 0, required = 0;
    int min = Integer.MAX_VALUE;
    String res = "";

    int[] windowFreq = new int[128];
    int[] targetFreq = new int[128];

    for (int i = 0; i < t.length(); i++) {
        targetFreq[t.charAt(i)]++;
    }

    for (int i = 0; i < 128; i++) {
        if (targetFreq[i] != 0) {
            required++;
        }
    }

    while (end < s.length()) {

        char c = s.charAt(end);
        windowFreq[c]++;

        if (windowFreq[c] == targetFreq[c]) {
            formed++;
        }

        while (formed == required) {

            if (end - start + 1 < min) {
                min = end - start + 1;
                res = s.substring(start, end + 1);
            }

            char startChar = s.charAt(start);
            windowFreq[startChar]--;

            if (windowFreq[startChar] < targetFreq[startChar]) {
                formed--;
            }

            start++;
        }

        end++;
    }

    return res;
}
    }
}
