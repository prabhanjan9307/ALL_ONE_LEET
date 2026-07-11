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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> r=new ArrayList<>();
        List<Integer> n=new ArrayList<>();
        PS(root,targetSum,r,n);
        return r;
    }
    public void PS(TreeNode node,int t,List<List<Integer>> r,List<Integer> new1)
    {
        if(node==null)
        return;
        
        new1.add(node.val);
        if(node.left==null && node.right==null && t==node.val)
        {
            r.add(new ArrayList<>(new1));
        }
        else
        {
            PS(node.left,t-node.val,r,new1);
            PS(node.right,t-node.val,r,new1);
        }
        new1.remove(new1.size()-1);
    }
}