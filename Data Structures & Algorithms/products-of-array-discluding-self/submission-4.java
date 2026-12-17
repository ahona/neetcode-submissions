class Solution {
    public int[] productExceptSelf(int[] nums) {
        
        if(nums == null || nums.length ==0) return null;

        //left prod
        int[] pLeftArr = new int[nums.length];
        int pleft = 1;
        pLeftArr[0]=1;
        for(int i=1; i<nums.length; i++){
            pleft = pleft*nums[i-1];
            pLeftArr[i]=pleft;
        }

        //right prod
        int[] pRightArr = new int[nums.length];
        int pRight = 1;
        pRightArr[nums.length-1] =1;
        for(int i=nums.length-2; i>=0; i--){
            pRight=pRight*nums[i+1];
            pRightArr[i] = pRight;
        }

        int[] res = new int[nums.length];
        for(int i=0; i<nums.length;i++){
            res[i]=pLeftArr[i]*pRightArr[i];
        }

        return res;
    }
}  
