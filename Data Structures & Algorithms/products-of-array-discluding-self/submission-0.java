class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] prefixProd = new int[nums.length];
        Arrays.fill(prefixProd, 1);
        int p = 1;

        for(int i=1; i<nums.length; i++){
            p *= nums[i-1];
            prefixProd[i] = p;
        }

        p=1;
        for(int i= nums.length-2; i>=0; i--){
            p*=nums[i+1];
            prefixProd[i] *= p;
        }

        return prefixProd;

    }
}  
