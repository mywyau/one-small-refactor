from models import TreeNode


class BSTIterator:
    def __init__(self, root: TreeNode | None) -> None:
        self.pending: list[TreeNode] = []
        self._push_left(root)

    def next(self) -> int:
        node = self.pending.pop()
        self._push_left(node.right)
        return node.val

    def has_next(self) -> bool:
        return bool(self.pending)

    def _push_left(self, node: TreeNode | None) -> None:
        while node is not None:
            self.pending.append(node)
            node = node.left
