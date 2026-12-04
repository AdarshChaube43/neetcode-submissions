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
    int maxD=0;
    public int maxDepth(TreeNode root) {
        findMaxD(root,0);
        return this.maxD;
    }
    private void findMaxD(TreeNode node, int d){
        if (node==null) return;
        d=d+1;
        this.maxD=Math.max(this.maxD,d);
        findMaxD(node.left,d);
        findMaxD(node.right,d);  
    }
}
