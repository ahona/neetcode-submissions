class Solution {
    public boolean isPalindrome(String s) {
        if(s==null || s.length()==0 ) return false;
        if(s.length()==1) return true;
        String newS = s.toLowerCase().replace(" ", "");

        int start=0, end=newS.length()-1;
        while(start<end){

            if(!inRange(newS.charAt(start))){
                start++;
                continue;
            }
            if(!inRange(newS.charAt(end))){
                end--;
                continue;
            }
            if(newS.charAt(start)==newS.charAt(end)){
                start++;
                end--;
            }else{
                return false;
            }
        }
     return true;
        
    }
    public boolean inRange(char c){
        return c>='a' && c<='z' || c>= '0' &&  c<='9';
    }
}
