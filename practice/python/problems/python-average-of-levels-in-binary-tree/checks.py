from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect([6.0, 5.5, 6.0], solution.average_of_levels(tree(6, tree(2, tree(4), tree(8)), tree(9))))
        self.expect([-2.0, -2.0], solution.average_of_levels(tree(-2, tree(-5), tree(1))))
        self.expect([8.0], solution.average_of_levels(tree(8)))
        self.expect([], solution.average_of_levels(None))
