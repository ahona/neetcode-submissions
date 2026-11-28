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
    public TreeNode invertTree(TreeNode root) {
        if(root == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        queue.offer(null);

        while(queue.size()>1){
            TreeNode curr = queue.poll();
            if(curr == null){
                queue.add(null);
                continue;
            }
            if(curr.left!=null) queue.add(curr.left);
            if(curr.right!=null) queue.add(curr.right);
            if(curr.left!=null && curr.right!=null){
                TreeNode temp = curr.left;
                curr.left = curr.right; 
                curr.right = temp;
            }else if(curr.right == null  && curr.left!=null){
                curr.right = curr.left;
                curr.left = null;
            }else if(curr.left == null && curr.right != null){
                curr.left = curr.right; 
                curr.right = null;
            }
        }
        return root;
    }
}
