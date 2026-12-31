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
        private int maxDiameter = 0;

            public int diameterOfBinaryTree(TreeNode root) {
                    dfs(root);
                            return maxDiameter;
                                }

                                    private int dfs(TreeNode node) {
                                            if (node == null) {
                                                        return 0;
                                                                }

                                                                        int leftHeight = dfs(node.left);
                                                                                int rightHeight = dfs(node.right);

                                                                                        // Longest path passing through this node (measured in edges)
                                                                                                maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);

                                                                                                        // Height of this subtree (number of nodes on longest downward path)
                                                                                                                return 1 + Math.max(leftHeight, rightHeight);
                                                                                                                    }
                                                                                                                    }
