class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    public int rob(TreeNode root) {
        int[] options = travel(root);
        return Math.max(options[0], options[1]);
    }

    public int[] travel(TreeNode root) {
        if (root == null) {
            return new int[2];
        }

        int[] left_tree = travel(root.left);
        int[] right_tree = travel(root.right);
        int[] options = new int[2];

        
        options[0] = root.val + left_tree[1] + right_tree[1];
        
        options[1] = Math.max(left_tree[0], left_tree[1]) +
                     Math.max(right_tree[0], right_tree[1]);

        return options;
    }
}

public class houseRobber {
    public static void main(String[] args) {

        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(1);

        Solution sol = new Solution();
        System.out.println("Maximum money: " + sol.rob(root));
    }
}
