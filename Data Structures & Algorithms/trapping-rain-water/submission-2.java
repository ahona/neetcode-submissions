class Solution {
    public int trap(int[] height) {
        
        if(height == null || height.length ==0) return 0;

        int[] lh = new int[height.length];
        int[] rh = new int[height.length];

        int lMax=0;
        lh[0]=0;
        for(int i=1; i<height.length; i++){
           lMax= Math.max(height[i-1], lMax);
           lh[i]=lMax;
        }

        int rMax=0;
        rh[height.length-1]=0;
        for(int i=height.length-2; i>=0; i--){
            rMax= Math.max(height[i+1], rMax);
            rh[i]=rMax;
        }

        int sum=0, maxSum=0;
        for(int i=0; i<height.length; i++){
           sum = Math.min(lh[i], rh[i]) - height[i];
           if(sum>0) maxSum+=sum;
        }

        return maxSum;
    }
}
