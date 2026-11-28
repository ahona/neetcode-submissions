class Solution {
    public int maxArea(int[] heights) {

        int n = heights.length;

        int start =0, end = heights.length-1, max = Integer.MIN_VALUE;

        while(start < end){

            int val = (end-start)*Math.min(heights[start], heights[end]);
            max = Math.max(max, val);    

            if(heights[start] < heights[end] )
                start++ ;
            else    
                end--;
        }
        return max;   
        
    }
}
