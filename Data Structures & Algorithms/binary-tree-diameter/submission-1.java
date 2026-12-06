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
    private int dia = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        // Integer dia = 0;
        depth(root);
        return dia;
    }



    public int depth(TreeNode root) {
        if(root == null) {
            return 0;
        }
        int rightLen = depth(root.right);
        int leftLen = depth(root.left);
        dia = Math.max(dia, rightLen + leftLen);
        return 1 + Math.max(depth(root.right), depth(root.left));
    }

}
