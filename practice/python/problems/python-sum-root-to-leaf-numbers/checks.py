from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(455, solution.sum_numbers(tree(2, tree(1, tree(7), tree(5)), tree(3))))
        self.expect(3, solution.sum_numbers(tree(0, tree(1), tree(2))))
        self.expect(7, solution.sum_numbers(tree(7)))
        self.expect(0, solution.sum_numbers(None))
