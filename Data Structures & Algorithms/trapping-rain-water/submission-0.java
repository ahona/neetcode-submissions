class Solution {
    public int trap(int[] height) {

        int n =height.length;
        int[] maxLH = new int[n];
        int[] maxRH = new int[n];
        int sum =0;


        maxLH[0] = height[0];
        for(int i=1; i<n; i++){
            maxLH[i] = Math.max(maxLH[i-1], height[i]); 
        }


        maxRH[n-1] = height[n-1];
        for(int i=n-2;i>0;i--){
            maxRH[i] = Math.max(maxRH[i+1], height[i]);
        }

        for(int i=0; i<n; i++){
            int water = Math.min(maxLH[i], maxRH[i]) - height[i];
            if(water>0){
            sum +=water;
            }

        }


    return sum;
        
    }
}
