from models import TreeNode


class BSTIterator:
    def __init__(self, root: TreeNode | None) -> None:
        pass

    def next(self) -> int:
        raise NotImplementedError

    def has_next(self) -> bool:
        raise NotImplementedError
