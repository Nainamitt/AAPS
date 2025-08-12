class mediansortedarray {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int[] arr = new int[n + m];
        int i = 0, j = 0, k = 0;

        while (i < m && j < n) {
            if (nums1[i] <= nums2[j]) {
                arr[k++] = nums1[i++];
            } else {
                arr[k++] = nums2[j++];
            }
        }

        while (i < m) {
            arr[k++] = nums1[i++];
        }

        while (j < n) {
            arr[k++] = nums2[j++];
        }

        int w = arr.length;

        if (w % 2 != 0) {
            return (double) (arr[w / 2]);
        } else {
            return (double) (arr[w / 2 - 1] + arr[w / 2]) / 2;
        }
    }

    public static void main(String[] args) {
        mediansortedarray sol = new mediansortedarray();
        int[] nums1 = {1, 3};
        int[] nums2 = {2};
        double median = sol.findMedianSortedArrays(nums1, nums2);
        System.out.println("Median: " + median);
    }
}
