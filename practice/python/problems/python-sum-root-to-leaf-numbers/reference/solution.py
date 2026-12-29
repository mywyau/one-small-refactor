from models import TreeNode


class Solution:
    def sum_numbers(self, root: TreeNode | None) -> int:
        return self.sum_paths(root, 0)

    def sum_paths(self, root: TreeNode | None, prefixValue: int) -> int:
        if root == None:
            return 0
        value = 10 * prefixValue + root.val
        if root.left == None and root.right == None:
            return value
        return self.sum_paths(root.left, value) + self.sum_paths(root.right, value)
