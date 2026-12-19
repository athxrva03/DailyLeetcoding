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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root == null){
            return result;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        boolean l2r = true;
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> ls = new ArrayList<>();

            for(int i = 0 ;  i < size ; i++){
                TreeNode node = q.remove();
                ls.add(node.val);

                if(node.left != null){
                    q.add(node.left);
                }
                if(node.right != null){
                    q.add(node.right);
                }
            }

            if(l2r){
                result.add(ls);
            }else{
                Collections.reverse(ls);
                result.add(ls);
            }
            l2r = !l2r;
        }

        return result;
    }
}