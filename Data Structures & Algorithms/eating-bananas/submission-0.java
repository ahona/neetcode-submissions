class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int maxBananas = 0;
        int ans=0;
        for(int i =0; i< piles.length; i++){
            maxBananas = Math.max(maxBananas, piles[i]);
        }

        int low = 1;
        int high = maxBananas;

        while(low<=high){
            int mid=(low+high)/2;
            int totalHours = calculateReqdTime(mid, piles);
            if(totalHours <= h){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ans;
    }

    public static int calculateReqdTime(int bananaPerHr, int[] piles){

        int totalHours = 0;
        for(int i=0;i<piles.length; i++){
            int hour = (int) Math.ceil((double) piles[i]/bananaPerHr);
            totalHours+=hour;
        }
        return totalHours;
    }
}
