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
    int maxd=0;
    public int diameterOfBinaryTree(TreeNode root) {
        calculateD(root,0);
        return this.maxd;
    }
    private int calculateD(TreeNode node, int height){
        int leftH=0;
        int rightH=0;
        int maxH=0;
        if(node.left!=null || node.right!=null){
            if(node.left!=null){
                leftH=calculateD(node.left,height); 
            }
             if(node.right!=null){
                rightH=calculateD(node.right,height); 
            }
        }

        this.maxd=Math.max((leftH+rightH),this.maxd);
        maxH = Math.max(leftH,rightH);
       return maxH+1;
    }
}
