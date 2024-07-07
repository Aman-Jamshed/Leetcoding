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
    TreeNode f = null;
    TreeNode s = null;
    TreeNode prev = null;
    public void inorder(TreeNode cur) {
        if(cur == null) return;

        inorder(cur.left);
        if(prev != null && cur.val < prev.val && f == null){
            f = prev;
            s = cur;

        }else if(prev != null && cur.val < prev.val && f != null){
            s = cur;
        }
        prev = cur;
        inorder(cur.right);
        
    }

    public void recoverTree(TreeNode root) {
        if(root == null) return;
        inorder(root);
        int temp = f.val;
        f.val = s.val;
        s.val = temp;


    }
}