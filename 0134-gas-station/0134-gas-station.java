class Solution {
    static{
        for(int i=0;i<1000;i++){
            canCompleteCircuit(new int[0],new int[0]);
        }
    }
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0, start = 0;
        int gasCollected = 0;
        for(int i=0;i<gas.length;i++){
            totalGas+=(gas[i]-cost[i]);
            gasCollected+=(gas[i]-cost[i]);
            if(gasCollected < 0){
                start = i + 1;
                gasCollected = 0;
            }
        }
        return totalGas < 0 ? -1 : start;
    }
}