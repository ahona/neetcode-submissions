class Solution {
    public boolean isPalindrome(String s) {
        int start = 0;
        String t = s.toLowerCase();
        int end = s.length()-1;
        while(start<end){
            while(start<end && !((t.charAt(start) >= 'a' && t.charAt(start) <='z') || (t.charAt(start) >= '0' && t.charAt(start) <= '9'))){
                start++;
            }
            while(start<end && !((t.charAt(end) >= 'a' && t.charAt(end) <='z') || (t.charAt(end) >= '0' && t.charAt(end) <= '9'))){
                end--;
            }

            if(t.charAt(start) != t.charAt(end)){
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
