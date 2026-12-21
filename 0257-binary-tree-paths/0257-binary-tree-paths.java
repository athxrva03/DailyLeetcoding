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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        path(root , sb , result);
        return result;
    }

    public void path(TreeNode root , StringBuilder sb , List<String> result){
        if(root == null){
            return;
        }

        int len = sb.length();
        if(len > 0){
            sb.append("->");
        }  
        sb.append(root.val);
        
        if(root.left == null && root.right == null){
            result.add(sb.toString());
        }else{
            path(root.left , sb , result);
            path(root.right , sb , result);
        }

        sb.setLength(len);
    }
}