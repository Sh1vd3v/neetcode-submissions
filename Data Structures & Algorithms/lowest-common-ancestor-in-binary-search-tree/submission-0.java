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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null) return null;
        // System.out.println(root.val);
        if(root.val == p.val || root.val == q.val) return root;
        if(p.val < root.val){
            // System.out.println("case 1");
            // System.out.println("root/" + root.val + " q" + q.val);
            if(q.val > root.val){
                System.out.println("returning");
                return root;
            }
            else {
                if(root.left!=null)
                    return lowestCommonAncestor(root.left, p, q);
            }
        }
        else if(p.val >= root.val) {
            if(q.val < root.val){
                return root;
            }
            else   
                if(root.right != null)
                    return lowestCommonAncestor(root.right, p ,q);
        }

        return null;
        
    }
}
