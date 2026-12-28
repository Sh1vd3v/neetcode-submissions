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

    private int maxSum = Integer.MIN_VALUE ;
    public int maxPathSum(TreeNode root) {
        helper(root);
        return maxSum;
    }

    private int helper(TreeNode root){

        if(root == null) return 0;

        int l = Math.max(helper(root.left), 0);
        int r = Math.max(helper(root.right),0);

        int subSum = l + r + root.val;
        int sum = Math.max(l , r) + root.val;

        maxSum = Math.max(maxSum,subSum);

        return sum;

    }
}
