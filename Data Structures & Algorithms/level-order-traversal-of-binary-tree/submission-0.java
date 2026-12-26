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
    public List<List<Integer>> levelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if(root == null) return ans;

        Deque<TreeNode> q = new ArrayDeque<>();

        q.offer(root);

        while(q.size() > 0){

            int n = q.size();
            ArrayList<Integer> temp = new ArrayList<>();

            while(n > 0){
                n--;
                TreeNode curr = q.poll();
                temp.add(curr.val);
                if(curr.left != null)
                    q.offer(curr.left);

                if(curr.right != null)  
                    q.offer(curr.right);
            }
            ans.add(temp);

        }

        return ans;
        
    }
}
