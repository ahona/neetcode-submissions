class Solution {
    public int jump(int[] nums) {

        int jumps =0, currentEnd =0, farthest=0;
        
        for(int i=0; i<nums.length-1; i++){

            //maxReach from that position
            farthest = Math.max(farthest, i+nums[i]);

            //after exploring current range expand it and inc jumps
            if(i==currentEnd){
                if(currentEnd == farthest) return -1; //cannot go further

                currentEnd=farthest;
                jumps++;

                if (currentEnd >= nums.length - 1) { //  end can be reached with this jump
                return jumps;
            }

            }
        }
        return jumps; 

    }
}
