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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if(subRoot == null || root == null) return false;
        Queue<TreeNode> queue = new LinkedList<TreeNode>();
        TreeNode curr = new TreeNode();
        List<TreeNode> nodesToCheck = new ArrayList<>();
        if(root!=null){
            queue.offer(root);
            while(!queue.isEmpty()){
                curr = queue.poll();
                if(curr == null) continue;
                if(curr.val == subRoot.val){
                   nodesToCheck.add(curr);                
                }
                if(curr.left!=null){
                    queue.add(curr.left);
                }
                if(curr.right!=null){
                    queue.add(curr.right);
                }    
            }

            if(!nodesToCheck.isEmpty()){
                for(TreeNode node : nodesToCheck){
                   boolean res = checkTree(node, subRoot);
                   if(res) return true;
                }
            }
        }
        return false;
    }

        public boolean checkTree(TreeNode root, TreeNode subRoot) {
            if(subRoot == null && root !=null) return false;
            if(subRoot != null & root == null ) return false;
            if(subRoot == null && root == null) return true;

            return root.val == subRoot.val && checkTree(root.left, subRoot.left) && checkTree(root.right, subRoot.right);


        }

    
}
