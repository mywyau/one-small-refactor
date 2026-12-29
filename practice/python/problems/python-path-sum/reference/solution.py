from models import TreeNode


class Solution:
    def has_path_sum(self, root: TreeNode | None, targetSum: int) -> bool:
        if root == None:
            return False
        remaining = targetSum - root.val
        if root.left == None and root.right == None:
            return remaining == 0
        return self.has_path_sum(root.left, remaining) or self.has_path_sum(root.right, remaining)
