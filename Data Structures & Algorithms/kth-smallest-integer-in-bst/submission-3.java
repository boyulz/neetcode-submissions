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
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> vals = new ArrayList<>();
        dfs(root, vals);
        for (int i = 1; i <= vals.size(); i ++) {
            if (i == k) {
                return vals.get(i-1);
            }
        }
        return 0;
    }

    private void dfs(TreeNode root, List<Integer> vals) {
        if (root == null) {
            return;
        }
        dfs(root.left, vals);
        vals.add(root.val);
        dfs(root.right, vals);
    }
}
