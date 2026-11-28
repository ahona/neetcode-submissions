class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        Stack<Integer> stack = new Stack<>();
        int[] result = new int[temperatures.length];

        int i=0;

        while(i < temperatures.length){
            if(!stack.isEmpty()){
                while(!stack.isEmpty() && temperatures[stack.peek()]<temperatures[i]){
                    int curr = stack.pop();
                    result[curr] = i-curr;
                }
            }
            stack.push(i);
            i++;
        }
        return result;
    }
}
