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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if(p == null && q == null) return true;
        if(p == null || q == null) return false;

        Queue<TreeNode> q1 = new LinkedList<>();
        q1.add(p);
        q1.add(q);
        while(!q1.isEmpty()){
            TreeNode node1 = q1.remove();
            TreeNode node2 = q1.remove();
            
            if(node1 == null && node2 == null){                    
                continue;
            }

            if(node1 == null || node2 == null){
                return false;
            }

            if(node1.val != node2.val){
                return false;
            }
                
            q1.add(node1.left);
            q1.add(node2.left);

            q1.add(node1.right);
            q1.add(node2.right);
        }
        return true;
    }
}