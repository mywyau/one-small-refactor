from models import TreeNode


class Solution:
    def get_minimum_difference(self, root: TreeNode | None) -> int:
        state = [0, 0, 2147483647]
        self.visit(root, state)
        return state[2]

    def visit(self, nodeValue: TreeNode | None, state: list[int]) -> None:
        if nodeValue == None:
            return
        self.visit(nodeValue.left, state)
        if state[0] == 1:
            state[2] = min(state[2], nodeValue.val - state[1])
        state[0] = 1
        state[1] = nodeValue.val
        self.visit(nodeValue.right, state)
