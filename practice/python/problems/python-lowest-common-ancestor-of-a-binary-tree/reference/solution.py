from models import TreeNode


class Solution:
    def lowest_common_ancestor(self, root: TreeNode | None, p: TreeNode | None, q: TreeNode | None) -> TreeNode | None:
        if root == None or root == p or root == q:
            return root
        left = self.lowest_common_ancestor(root.left, p, q)
        right = self.lowest_common_ancestor(root.right, p, q)
        if left != None and right != None:
            return root
        if left != None:
            return left
        return right
