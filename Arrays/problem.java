public class problem {
    public static void main(String[] args) {
        Solution sol = new Solution();

        int[] gas = {1, 2, 3, 4, 5};
        int[] cost = {3, 4, 5, 1, 2};

        int startIndex = sol.canCompleteCircuit(gas, cost);
        System.out.println("Starting gas station index: " + startIndex);
    }
}

class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalCost = 0;
        int totalGas = 0;

        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
        }

        for (int i = 0; i < cost.length; i++) {
            totalCost += cost[i];
        }

        if (totalGas < totalCost) {
            return -1;
        }

        int start = 0;
        int currSum = 0;

        for (int i = 0; i < gas.length; i++) {
            currSum += gas[i] - cost[i];

            if (currSum < 0) {
                start = i + 1;
                currSum = 0;
            }
        }
        return start;
    }
}
