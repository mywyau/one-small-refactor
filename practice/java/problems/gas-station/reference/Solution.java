class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int start = 0;
        int tank = 0;
        int total = 0;
        for (int station = 0; station < gas.length; station++) {
            int contribution = gas[station] - cost[station];
            total += contribution;
            tank += contribution;
            if (tank < 0) {
                start = station + 1;
                tank = 0;
            }
        }
        if (total < 0) {
            return -1;
        }
        return start;
    }
}
