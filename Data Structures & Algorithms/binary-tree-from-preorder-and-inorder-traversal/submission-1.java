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

    private int preInd = 0;
    private int inInd = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        return dfs(preorder, inorder, Integer.MAX_VALUE);
        
    }

    private TreeNode dfs(int [] pre, int [] in, int limit){

        if(preInd >= pre.length) return null;

        if(in[inInd] == limit){
            inInd++;
            return null;
        }

        TreeNode curr = new TreeNode(pre[preInd++]);

        curr.left = dfs(pre , in , curr.val);
        curr.right = dfs(pre, in ,limit);

        return curr;

    }


}
