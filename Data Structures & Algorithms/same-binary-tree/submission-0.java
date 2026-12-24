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
    private boolean isSameTree=true;
    public boolean isSameTree(TreeNode p, TreeNode q) {
        checkSameTree(p,q);
        return this.isSameTree;
    }

    private void checkSameTree(TreeNode p, TreeNode q){

        if(p==null && q==null) return;
        
        // need to add return statement
        if(p!=null && q!=null && p.val==q.val){
            checkSameTree(p.left,q.left);
            checkSameTree(p.right,q.right);
        }else{
            this.isSameTree=false;
            return;
        }
        

    }
}
