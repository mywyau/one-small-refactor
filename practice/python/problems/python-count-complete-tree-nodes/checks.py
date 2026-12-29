from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(6, solution.count_nodes(tree(1, tree(2, tree(4), tree(5)), tree(3, tree(6), None))))
        self.expect(3, solution.count_nodes(tree(1, tree(2), tree(3))))
        self.expect(2, solution.count_nodes(tree(2, tree(1), None)))
        self.expect(0, solution.count_nodes(None))
