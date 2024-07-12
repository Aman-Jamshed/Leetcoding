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
    int ans = 0;
    public int diameterOfBinaryTree(TreeNode root) {
        helper(root);

        return ans;

        
    }

    int helper(TreeNode root){
        if(root == null){
            return -1; 
        }

        int lt = helper(root.left);
        int rt = helper(root.right);


        ans = Math.max(ans , lt + rt + 2);

        return Math.max(lt,rt) + 1;

    }
}