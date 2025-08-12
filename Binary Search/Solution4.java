class Solution4 {
    public int findPeakElement(int[] nums) {
        if (nums.length == 1) return 0;
        if (nums[0] > nums[1]) return 0;
        if (nums[nums.length - 1] > nums[nums.length - 2]) return nums.length - 1;

        int low = 1;
        int high = nums.length - 2;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (nums[mid] > nums[mid - 1] && nums[mid] > nums[mid + 1]) {
                return mid;
            } else if (nums[mid] < nums[mid - 1]) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }
}

public class Main {
    public static void main(String[] args) {
        Solution4 sol = new Solution4();

        int[] nums1 = {1, 2, 3, 1};
        int[] nums2 = {1, 2, 1, 3, 5, 6, 4};
        int[] nums3 = {6, 5, 4, 3, 2, 1};

        System.out.println("Peak index in nums1: " + sol.findPeakElement(nums1)); // Expected: 2
        System.out.println("Peak index in nums2: " + sol.findPeakElement(nums2)); // Expected: 5
        System.out.println("Peak index in nums3: " + sol.findPeakElement(nums3)); // Expected: 0
    }
}
