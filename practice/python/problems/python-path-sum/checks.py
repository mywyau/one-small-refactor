from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(True, solution.has_path_sum(tree(4, tree(2, tree(1), None), tree(7, tree(-3), None)), 7))
        self.expect(False, solution.has_path_sum(tree(4, tree(2, tree(1), None), tree(7, tree(-3), None)), 6))
        self.expect(False, solution.has_path_sum(None, 0))
        self.expect(True, solution.has_path_sum(tree(-2, None, tree(-3)), -5))
