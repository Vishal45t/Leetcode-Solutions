class Solution {
    public static boolean PathSum(TreeNode root, int targetSum, int currSum) {

        // Check leaf node
        if (root.left == null && root.right == null) {
            return currSum == targetSum;
        }

        // Check left subtree
        if (root.left != null) {
            if (PathSum(root.left, targetSum, currSum + root.left.val)) {
                return true;
            }
        }

        // Check right subtree
        if (root.right != null) {
            if (PathSum(root.right, targetSum, currSum + root.right.val)) {
                return true;
            }
        }

        return false;
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }

        return PathSum(root, targetSum, root.val);
    }
}