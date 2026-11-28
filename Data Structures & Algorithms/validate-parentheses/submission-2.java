class Solution {
    public boolean isValid(String s) {

        if(s == null || s.isEmpty()) return false;

        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put(']', '[');
        map.put('}', '{');
        Stack<Character> stack = new Stack<>();

        char[] charArray = s.toCharArray();
        int start=0;
     while(start<s.length()){
        char c = charArray[start];
        if(c == '(' || c == '{' || c == '['){
            stack.push(c);
        }else{
            if(!stack.isEmpty()){
                if(stack.peek() == map.get(c)){
                    stack.pop();
                }else{
                    return false;
                }
            }else{
                return false;
            }
        }
        start++;
     }

     if(stack.isEmpty()) return true;
     else return false;
        
    }
}
