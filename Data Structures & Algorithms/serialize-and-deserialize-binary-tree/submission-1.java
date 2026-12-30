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

public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        Deque<TreeNode> q = new LinkedList<>();

        if(root == null) return "N";
        StringBuilder str = new StringBuilder();

        q.offer(root);

        while(!q.isEmpty()){
            int n = q.size();

            while(n>0){
                TreeNode temp = q.poll();

                if(temp == null) str.append("N,");
                else 
                {
                    str.append(temp.val + ",");

                    q.offer(temp.left);
                    q.offer(temp.right);
                }
                n--;
            }

        }
        // System.out.println(str.toString());
        return str.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {

        String[] vals = data.split(",");

        if(vals[0] == "N") return null;
        // System.out.println(Integer.parseInt(vals[0]));

        TreeNode root = new TreeNode(Integer.parseInt(vals[0]));

        Deque<TreeNode> q = new LinkedList<>();

        q.offer(root);
        int index = 1;

        while(!q.isEmpty()){
            TreeNode temp = q.poll();

            System.out.println(vals[index]);

            if(!vals[index].equals("N")){
                temp.left = new TreeNode(Integer.parseInt(vals[index]));
                q.offer(temp.left);
                // System.out.println(vals[index]);
                // System.out.println(temp.left.val);
            }
            index++;

            if(!vals[index].equals("N")){
                temp.right = new TreeNode(Integer.parseInt(vals[index]));
                q.offer(temp.right);
            // System.out.println(temp.right.val);
            }
            index++;

        }

        return root;

        
        
    }
}
