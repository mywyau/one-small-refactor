from models import TreeNode


class Solution:
    def count_nodes(self, root: TreeNode | None) -> int:
        if root == None:
            return 0
        left = root
        right = root
        leftDepth = 0
        rightDepth = 0
        while left != None:
            leftDepth += 1
            left = left.left
        while right != None:
            rightDepth += 1
            right = right.right
        if leftDepth == rightDepth:
            return (1 << leftDepth) - 1
        return 1 + self.count_nodes(root.left) + self.count_nodes(root.right)
