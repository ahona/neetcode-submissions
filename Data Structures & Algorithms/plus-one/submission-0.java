class Solution {
    public int[] plusOne(int[] digits){
        int carry =1, sum =0, remainder = 1, count = digits.length;
        int res[] = new int[digits.length+1];
        int resNoCarry[] = new int[digits.length];


        for(int i = digits.length-1; i>=0; i--){

            sum = carry + digits[i];
            remainder = sum %10;
            res[count] = remainder;
            count--;
            carry = sum/10;

        }
        if(carry !=0)
            res[count] = carry;

        if(res[0] == 0){
            for(int i=1; i<res.length; i++){
                resNoCarry[i-1] = res[i];
            }
            return resNoCarry;
        }
        return res; 
    }
}
