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
    public List<List<Integer>> levelOrder(TreeNode root) {

        if(root == null) return new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        queue.add(null);
        List<Integer> levelNodes = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();

        while(queue.size() > 1){
            TreeNode curr = queue.poll();

            if(curr == null){
                result.add(levelNodes);
                levelNodes = new ArrayList<>();
                queue.add(null);
            }else{
                levelNodes.add(curr.val);
                if(curr.left!=null){
                    queue.add(curr.left);
                }
                if(curr.right!=null){
                    queue.add(curr.right);
                }
            }
        }

        if(levelNodes.size() > 0 ){
            result.add(levelNodes);
        }

        return result;
    }
}
