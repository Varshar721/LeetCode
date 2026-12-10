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
    private TreeNode build(int[] preorder, int left, int right,
                       int[] preIndex, Map<Integer, Integer> map) {

    if (left > right) {
        return null;
    }

    int value = preorder[preIndex[0]++];

    TreeNode root = new TreeNode(value);

    int mid = map.get(value);

    root.left = build(preorder, left, mid - 1, preIndex, map);
    root.right = build(preorder, mid + 1, right, preIndex, map);

    return root;
}
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int[] preIndex = {0};

Map<Integer, Integer> map = new HashMap<>();

for (int i = 0; i < inorder.length; i++) {
    map.put(inorder[i], i);
}

return build(preorder, 0, inorder.length - 1, preIndex, map);
    }
}