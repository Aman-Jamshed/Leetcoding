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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null){
            return ans;
        }

        TreeNode cur = root;

        while(cur != null){
            if(cur.left == null){
                ans.add(cur.val);
                cur = cur.right;

            }else{
                TreeNode curp1 = cur.left;

                while(curp1.right != null && curp1.right != cur){
                    curp1 = curp1.right;
                }

                if(curp1.right == null){
                    curp1.right = cur;
                    ans.add(cur.val);
                    cur = cur.left;

                }else{ // curp1.right == curr
                    curp1.right  = null;
                    cur = cur.right;

                }

            }
        }

        return ans;

        
    }
}