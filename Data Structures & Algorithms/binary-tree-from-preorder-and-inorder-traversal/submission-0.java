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

    private HashMap<Integer, Integer> hm = new HashMap<>();
    private int preInd = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        
        for(int i = 0 ; i < inorder.length ; i++){
            hm.put(inorder[i], i);
        }   

        return dfs(preorder, inorder, 0, inorder.length - 1);
    }

    private TreeNode dfs(int [] pre, int [] in , int l , int r){

        if(l > r) return null;
        if(preInd >= pre.length) return null;

        TreeNode root = new TreeNode(pre[preInd++]);

        int mid = hm.get(root.val);

        root.left = dfs(pre, in, l , mid - 1);
        root.right = dfs(pre, in , mid + 1, r);

        return root;


    }
}
