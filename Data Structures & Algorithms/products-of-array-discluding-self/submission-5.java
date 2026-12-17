class Solution {
    public int[] productExceptSelf(int[] nums) {
        
       if(nums ==null || nums.length == 0) return new int[]{};

      int len = nums.length;
      int[] left = new int[len];
      int[] right = new int[len];
      int[] res = new int[len];

      left[0]=1;
      right[len-1]=1;

      int p=1;  
      for(int i=1; i<len;i++){
        p=p*nums[i-1];
        left[i] = p;
      }

      p=1;
      for(int i=len-2; i>=0; i--){
        p=p*nums[i+1];
        right[i] =p;
      }

      for(int i=0; i<len; i++){
        res[i] = left[i]*right[i];
      }

    return res;     
    }
}  
