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
       if(root==null)
       return 0;
       return max(root,0);
    }
    public int max(TreeNode root,int i)
    {
        if(root==null)
        return i;
        i++;
        int left=max(root.left,i);
        int right=max(root.right,i);
        return Math.max(left,right);
    }
}