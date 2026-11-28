class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1 == null || s1.isEmpty() || s2 == null || s2.isEmpty()) return false;

        int start =0;
        int end = s1.length()-1;

        char[] c1 = s1.toCharArray();
        Arrays.sort(c1);
        String newS1 = new String(c1);


        while(end < s2.length()){

            String curr = s2.substring(start, end+1);
            char[] c = curr.toCharArray();
            Arrays.sort(c);
            String newCurr = new String(c);

            if(newCurr.equals(newS1)) return true;

            start++;
            end++;
        }
        return false;
    }
}
