public class Main {
    public static void main(String[] args) {
        Solution6 sol = new Solution6();
        
        int[] nums1 = {1,1,2,3,3,4,4,8,8};
        int[] nums2 = {3,3,7,7,10,11,11};
        
        System.out.println("Single element in nums1: " + sol.singleNonDuplicate(nums1));
        System.out.println("Single element in nums2: " + sol.singleNonDuplicate(nums2));
    }
}

class Solution6 {
    public int singleNonDuplicate(int[] nums) {
        int low = 0;
        int high = nums.length - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (mid % 2 == 1) {
                mid--; // ensure mid is even
            }

            if (nums[mid] == nums[mid + 1]) {
                low = mid + 2;
            } else {
                high = mid;
            }
        }
        return nums[low];
    }
}
