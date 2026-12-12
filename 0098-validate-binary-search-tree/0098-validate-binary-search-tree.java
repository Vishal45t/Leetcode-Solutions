/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public static void validate(TreeNode root, List<Integer> ls){
        if(root == null){
            return;
        }

        validate(root.left, ls);
        ls.add(root.val);
        validate(root.right, ls);
    }
    public boolean isValidBST(TreeNode root) {
        List<Integer> ls = new ArrayList<>();
        int prev = Integer.MIN_VALUE;

        validate(root, ls);

        for(int i = 1; i < ls.size(); i++){
            if(ls.get(i) <= ls.get(i-1)){
                return false;
            }
        }

        return true;
    }
}