class Solution {
    public int[] productExceptSelf(int[] nums) {

      if(nums ==null || nums.length == 0) return new int[]{};

      int[] prevA = new int[nums.length];
      prevA[0]=1;
      int prev=1;
      for(int i=1; i<nums.length; i++){
        prev=prev*nums[i-1];
        prevA[i] = prev;
      }

      int[] postA = new int[nums.length];
      postA[nums.length-1] =1;
      int post=1;
      for(int i=nums.length-2; i>=0; i--){
        post=post*nums[i+1];
        postA[i] = post;
      }

      for(int i=0; i<nums.length; i++){
        nums[i] = postA[i]*prevA[i];
      }

      return nums;
    }
}  
