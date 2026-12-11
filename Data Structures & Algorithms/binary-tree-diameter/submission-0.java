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
//assuming height as max depth
class Solution {
    public int height(TreeNode root){
        if (root==null){
            return 0;
        }
        int left=height(root.left);
        int right=height(root.right);
        return 1+(Math.max(right,left));
    }

    public int diameterOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
    int height1=height(root.left);
    int height2=height(root.right);
    int currentDiameter=height1+height2;
    int leftDiameter=diameterOfBinaryTree(root.left);
    int rightDiameter=diameterOfBinaryTree(root.right);
   //longest path
    return Math.max(currentDiameter,Math.max(leftDiameter,rightDiameter));   
        
    }
}
