from models import TreeNode


class Solution:
    def build_tree(self, inorder: list[int], postorder: list[int]) -> TreeNode | None:
        positions = {}
        for index in range(len(inorder)):
            positions[inorder[index]] = index
        return self.build(postorder, positions, 0, len(inorder), len(postorder))

    def build(self, postorder: list[int], positions: dict[int, int], start: int, end: int, postEnd: int) -> TreeNode | None:
        if start >= end:
            return None
        value = postorder[postEnd - 1]
        middle = positions.get(value, 0)
        left = self.build(postorder, positions, start, middle, postEnd - (end - middle))
        right = self.build(postorder, positions, middle + 1, end, postEnd - 1)
        return TreeNode(value, left, right)
