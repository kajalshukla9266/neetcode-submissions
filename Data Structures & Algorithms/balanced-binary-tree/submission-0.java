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
    public int height(TreeNode root){
        if(root==null){
            return 0;
        }
        int right=height(root.right);
        int left=height(root.left);
        return 1+(Math.max(right,left));
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null){
        return true;
        }
        int height1=height(root.left);
        int height2=height(root.right);
        if(Math.abs(height1-height2)>1){//math.abs postive bnata hai kisi bhi number ko
            return false;
        }
        return isBalanced(root.left)&&isBalanced(root.right);
               
    }
}
