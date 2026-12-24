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
    private boolean isBalanced=true;
    public boolean isBalanced(TreeNode root) {
        checkIsBalanced(root);
        return this.isBalanced;

    }
    private int checkIsBalanced(TreeNode node){
        if(node==null) return 0;
        int leftHeight = 1+checkIsBalanced(node.left);
        int rightHeight = 1+checkIsBalanced(node.right);
        if (Math.abs(leftHeight-rightHeight)>1){
            this.isBalanced=false;
        }
        return Math.max(leftHeight,rightHeight);

    }
}
