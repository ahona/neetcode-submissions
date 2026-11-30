class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        if(gas == null || gas.length ==0 || cost == null || cost.length == 0) return -1;
        //totalTank, currentTank, balance

        int totalTank=0, currentTank=0, balance =0, start=0, totalCost =0;

        for(int i=0 ; i<gas.length; i++){
            totalTank +=gas[i];
            totalCost +=cost[i];
        }
        if (totalTank < totalCost) return -1;


        //calculate current and totalTank
        totalTank=0;
        for(int i=0; i<gas.length; i++){

            balance = gas[i] - cost[i];
            totalTank+=balance;
            currentTank+=balance;

            if(currentTank < 0){
                start=i+1;
                currentTank=0;
            }

        }
        return (totalTank >= 0) ? start:-1;
        
    }
}
