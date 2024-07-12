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
    public int maxDepth(TreeNode root) {
        
        int ans = helper(root);

        if(ans == -1){
            return 0;
        }

        return ans;
        
    }

    int helper(TreeNode root){
         if(root == null){
            return -1;
        }

        int lt = maxDepth(root.left);
        int rt = maxDepth(root.right);

        return Math.max(lt, rt) + 1;

    }
}