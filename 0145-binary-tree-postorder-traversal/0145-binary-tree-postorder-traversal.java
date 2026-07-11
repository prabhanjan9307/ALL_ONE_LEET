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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> r=new ArrayList<>();
        PII(root,r);
        return r;
    }
    public void PII(TreeNode root,List<Integer> r)
    {
        if(root==null)
        return;
        PII(root.left,r);
        PII(root.right,r);
        r.add(root.val);
    }
}