from models import TreeNode


class Solution:
    def flatten(self, root: TreeNode | None) -> None:
        current = root
        while current != None:
            if current.left != None:
                last = current.left
                while last.right != None:
                    last = last.right
                last.right = current.right
                current.right = current.left
                current.left = None
            current = current.right
