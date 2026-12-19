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
    
    public String serializeTree(TreeNode root){

        if(root == null) return "$#";

        return "$"+root.val + serializeTree(root.left) + serializeTree(root.right);

    }


    public int[] zAlgorithm(String str){

        int n = str.length();
        int l = 0 , r = 0 ;
        int[] z = new int[n];
        for(int i = 1 ; i < n ; i++){

            if( i < r){
                z[i] = Math.min(z[i - l], r - i + 1);
            }

            while( i + z[i] < n && str.charAt(z[i] + i) == str.charAt(z[i])) z[i]++;

            if(i + z[i] - 1 > r){
                l = i;
                r = i + z[i];
            }

        }

        return z;


    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        String sRoot = serializeTree(root);
        String srRoot = serializeTree(subRoot);

        String zString = srRoot + "|" + sRoot;

        int [] z = zAlgorithm(zString);

        for(int num : z){
            if ( num == srRoot.length()) return true;
        }

        return false;


    }
}
