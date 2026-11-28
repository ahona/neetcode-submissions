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
    int preIndex;
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < inorder.length; i++){
            map.put(inorder[i], i);
        }
        return constructTree(preorder, map, 0, inorder.length-1);
        
    }


     public TreeNode constructTree(int[] preorder, Map<Integer, Integer> inorderMap, int inStart, int inEnd){

        if(inStart > inEnd) return null;

        int key = preorder[preIndex++];
        TreeNode root = new TreeNode(key);
        
        int inIndex = inorderMap.get(key);
        root.left = constructTree(preorder, inorderMap, inStart, inIndex-1);
        root.right = constructTree(preorder, inorderMap, inIndex+1, inEnd);

        return root;
     }

}
