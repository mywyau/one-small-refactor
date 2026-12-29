from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.is_symmetric(None))
        self.expect(True, solution.is_symmetric(tree(1, tree(3, tree(7), tree(8)), tree(3, tree(8), tree(7)))))
        self.expect(False, solution.is_symmetric(tree(1, tree(2, None, tree(3)), tree(2, None, tree(3)))))
        self.expect(False, solution.is_symmetric(tree(4, tree(2), tree(1))))
