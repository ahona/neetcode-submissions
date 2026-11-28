class Solution {
    public int maxArea(int[] heights) {

        int start=0, end=heights.length-1, maxWater=0;

        while(start<end){
            int water = Math.min(heights[start], heights[end])*(end-start);
            maxWater = Math.max(maxWater, water);
            if(heights[start]<=heights[end]){
                start++;
            }else{
                end--;
            }
        }
        return maxWater;
    }
}
