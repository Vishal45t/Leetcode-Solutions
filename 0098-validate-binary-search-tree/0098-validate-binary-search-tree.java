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
    public static void validate(TreeNode root, List<Integer> ans){
        if(root == null){
            return;
        }

        validate(root.left, ans);
        ans.add(root.val);
        validate(root.right, ans);
    }
    public boolean isValidBST(TreeNode root) {
        List<Integer> ans = new ArrayList<>();

        validate(root, ans);

        int small = ans.get(0);
        for(int i = 1; i < ans.size(); i++){
            if(ans.get(i) > small){
                small = ans.get(i);
            }else{
                return false;
            }
        }
        return true;
    }
}