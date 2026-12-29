from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.tree_eq(tree(5, tree(2, tree(-1), tree(3)), tree(8)), solution.build_tree([-1, 2, 3, 5, 8], [-1, 3, 2, 8, 5]))
        self.tree_eq(tree(3, tree(2, tree(1), None), None), solution.build_tree([1, 2, 3], [1, 2, 3]))
        self.tree_eq(tree(9), solution.build_tree([9], [9]))
        self.tree_eq(None, solution.build_tree([], []))
