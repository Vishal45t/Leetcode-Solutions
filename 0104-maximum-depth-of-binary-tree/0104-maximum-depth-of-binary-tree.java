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
    public int maxDepth(TreeNode root) {
        Queue<TreeNode> pq = new LinkedList<>();
        int length = 0;
        if(root == null){
            return 0;
        }

        pq.add(root);

        while (!pq.isEmpty()) {
            int len = pq.size();

            while (len > 0) {
                TreeNode ele = pq.poll();
                if (ele.left != null) {
                    pq.add(ele.left);
                }
                if (ele.right != null) {
                    pq.add(ele.right);
                }
                len--;
            }
                length++;
        }
        return length;
    }
}