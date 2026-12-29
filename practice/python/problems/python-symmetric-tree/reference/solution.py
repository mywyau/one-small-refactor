from models import TreeNode


class Solution:
    def is_symmetric(self, root: TreeNode | None) -> bool:
        return root == None or self.mirror(root.left, root.right)

    def mirror(self, left: TreeNode | None, right: TreeNode | None) -> bool:
        if left == None or right == None:
            return left == right
        return left.val == right.val and self.mirror(left.left, right.right) and self.mirror(left.right, right.left)
