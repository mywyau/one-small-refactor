from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([[4], [7, 2], [1, 3, 5, 9]], solution.zigzag_level_order(tree(4, tree(2, tree(1), tree(3)), tree(7, tree(5), tree(9)))))
        self.expect([[1], [2], [3, 4]], solution.zigzag_level_order(tree(1, None, tree(2, tree(3), tree(4)))))
        self.expect([], solution.zigzag_level_order(None))
        self.expect([[8]], solution.zigzag_level_order(tree(8)))
