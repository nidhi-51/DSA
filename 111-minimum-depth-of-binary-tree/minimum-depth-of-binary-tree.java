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
    public int minDepth(TreeNode root) {
        if(root == null){
            return 0;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int count = 1;
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            for(int i = 0; i < levelSize; i++){
                 TreeNode currentLevel = queue.poll();
                 if(currentLevel.left == null && currentLevel.right == null){
                    return count;
                 }
                 if(currentLevel.left != null){
                    queue.offer(currentLevel.left);
                 }
                 if(currentLevel.right != null){
                    queue.offer(currentLevel.right);
                 }
            }
            count++;
        }
        return count;
    }
}