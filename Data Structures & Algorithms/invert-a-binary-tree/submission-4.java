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
    public TreeNode invertTree(TreeNode root) {
        if(root!=null ){
            invertTreeRecurcively(root);
        } 
        
        return root;
    }
    private void invertTreeRecurcively(TreeNode node){
        if(node.left!=null || node.right!=null){
            if(node.left!=null &&(node.left.left!=null || node.left.right!=null)){
                invertTreeRecurcively(node.left);
            }
            if(node.right!=null && (node.right.left!=null || node.right.right!=null)){
                invertTreeRecurcively(node.right);
            }
           
        }
        
        TreeNode temp = node.left;
        node.left=node.right;
        node.right = temp;
        
        return;
    }
}
