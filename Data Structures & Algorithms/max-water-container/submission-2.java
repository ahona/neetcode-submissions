class Solution {
    public int maxArea(int[] heights) {

        if(heights == null || heights.length ==0 ) return 0;

        int l=0, r=heights.length-1, max=Integer.MIN_VALUE;
        int water=0;
        while(l<r){
            water = Math.min(heights[l],heights[r]) * (r-l);
            max = Math.max(water, max);
            if(heights[l] < heights[r])
                l++;
            else
                r--;
        }

    return max;

      
    }
}
