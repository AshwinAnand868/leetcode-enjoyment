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

    private void helper(TreeNode root, List<String> result, StringBuilder temp) {

        if (root == null) return;

        int len = temp.length();

        if (len == 0) {
            temp.append(root.val);
        } else {
            temp.append("->").append(root.val);
        }

        if (root.left == null && root.right == null) {
            result.add(temp.toString());
            temp.setLength(len);
            return;
        }

        helper(root.left, result, temp);
        helper(root.right, result, temp);

        temp.setLength(len);
    }

    public List<String> binaryTreePaths(TreeNode root) {

        List<String> result = new ArrayList<>();

        if (root == null) return result;

        helper(root, result, new StringBuilder());

        return result;
    }
}