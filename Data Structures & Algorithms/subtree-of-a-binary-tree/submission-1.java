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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return traverse(root,subRoot);
    }

    private boolean traverse(TreeNode root, TreeNode subRoot){
        if(root == null) return false;

        if(root.val == subRoot.val){
            if(checkSimilarity(root , subRoot)) return true;
        }

        return traverse(root.left, subRoot) || traverse(root.right, subRoot);

    }

    private boolean checkSimilarity(TreeNode p , TreeNode q){

        if(p == null & q == null) return true;

        if(p == null || q == null || p.val != q.val) return false;


        return checkSimilarity(p.left, q.left) && checkSimilarity(q.right, p.right);

    }
}
