import java.util.*;

class Solution5 {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums1) {
            set.add(num);
        }

        Set<Integer> set2 = new HashSet<>();
        for (int val : nums2) {
            if (set.contains(val)) {
                set2.add(val);
            }
        }

        int[] result = new int[set2.size()];
        int i = 0;
        for (int num : set2) {
            result[i++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        Solution5 sol = new Solution5();

        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        int[] result = sol.intersection(nums1, nums2);
        System.out.println(Arrays.toString(result)); // Expected: [2]
    }
}
