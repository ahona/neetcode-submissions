class Solution {
    public int[] twoSum(int[] numbers, int target) {

        if(numbers == null || numbers.length==0)return null;

        int start=0, end=numbers.length-1;

        while(start<end){
            int currVal =numbers[start]+numbers[end]; 
            if(currVal == target){
                return new int[]{start+1,end+1};
            }else if(currVal > target){
                end--;
            }else{
                start++;
            }
        }
        return null;
    }
}
