class Solution2 {
    public int[] searchRange(int[] nums, int target) {
        if (nums.length == 0) {
            return new int[] {-1, -1};
        }

        int high = nums.length - 1;
        int low = 0;
        int[] result = new int[2];

        // First occurrence
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        if (nums[low] != target) {
            return new int[] {-1, -1};
        }

        result[0] = low;
        high = nums.length;

        // Last occurrence
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        result[1] = low - 1;
        return result;
    }

    public static void main(String[] args) {
        Solution2 sol = new Solution2();
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] ans = sol.searchRange(nums, target);
        System.out.println("[" + ans[0] + ", " + ans[1] + "]");
    }
}
