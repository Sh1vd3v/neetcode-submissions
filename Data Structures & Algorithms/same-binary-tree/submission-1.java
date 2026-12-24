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
    public boolean isSameTree(TreeNode p, TreeNode q) {

        return checkSimilarity(p,q);
        
    }

    private boolean checkSimilarity(TreeNode p , TreeNode q){

        if(p == null && q == null) return true;

        if((p == null && q!=null) || (q==null && p!=null) || p.val != q.val) return false;

        return checkSimilarity(p.left, q.left) && checkSimilarity(p.right, q.right);

    }
}
