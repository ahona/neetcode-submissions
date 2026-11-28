class Solution {
    public boolean isHappy(int n) {
        
        List<Integer> arrList = new ArrayList<>();

        int sum = checkNum(n);
        if(sum == 1) return true;
        else{
            while(sum != 1){
              sum = checkNum(sum);
              if(arrList.contains(sum)) return false;
              arrList.add(sum);
            }
            return true;
        }
    }

    public int checkNum(int n){
        int sum = 0;
        while(n>0){
            int digit = n%10;
            n = n/10;
            sum += digit*digit;
        }
        return sum;
    }
}
