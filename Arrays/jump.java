import java.util.*;

public class jump {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read size of array
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        Solution ob = new Solution();
        int ans = ob.jump(nums);
        System.out.println(ans);
    }
}

class Solution {
    public int jump(int[] nums) {
        int totalJump = 0;
        int destination = nums.length - 1;
        int coverage = 0;
        int lastJumpIdx = 0;

        if (nums.length == 1) {
            return 0;
        }

        for (int i = 0; i < nums.length; i++) {
            coverage = Math.max(coverage, i + nums[i]);

            if (i == lastJumpIdx) {
                lastJumpIdx = coverage;
                totalJump++;

                if (coverage >= destination) {
                    return totalJump;
                }
            }
        }
        return totalJump;
    }
}
