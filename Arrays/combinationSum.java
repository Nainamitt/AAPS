import java.util.*;

public class combinationSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read number of candidates
        int n = sc.nextInt();
        int[] candidates = new int[n];
        for (int i = 0; i < n; i++) {
            candidates[i] = sc.nextInt();
        }

        // Read target
        int target = sc.nextInt();

        Solution ob = new Solution();
        List<List<Integer>> ans = ob.combinationSum(candidates, target);

        // Print the result
        for (List<Integer> list : ans) {
            System.out.println(list);
        }
    }
}

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> curr = new ArrayList<>();
        recursion(candidates, target, 0, curr, result);
        return result;
    }

    private void recursion(int[] candidates, int target, int ind, List<Integer> curr, List<List<Integer>> result) {
        if (ind == candidates.length) {
            if (target == 0) {
                result.add(new ArrayList<>(curr));
            }
            return;
        }

        if (candidates[ind] <= target) {
            curr.add(candidates[ind]);
            recursion(candidates, target - candidates[ind], ind, curr, result);
            curr.remove(curr.size() - 1);
        }

        recursion(candidates, target, ind + 1, curr, result);
    }
}
