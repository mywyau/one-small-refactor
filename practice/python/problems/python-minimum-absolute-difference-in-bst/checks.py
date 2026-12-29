from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(1, solution.get_minimum_difference(tree(7, tree(3, tree(1), tree(6)), tree(11))))
        self.expect(3, solution.get_minimum_difference(tree(4, tree(1), tree(10))))
        self.expect(5, solution.get_minimum_difference(tree(8, None, tree(13))))
        self.expect(1, solution.get_minimum_difference(tree(2, tree(1), None)))
