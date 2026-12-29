from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = tree(4, tree(2, tree(1), tree(3)), tree(6, None, tree(7)))
        solution.flatten(input1)
        self.tree_eq(tree(4, None, tree(2, None, tree(1, None, tree(3, None, tree(6, None, tree(7)))))), input1)
        input2 = tree(2, tree(1), None)
        solution.flatten(input2)
        self.tree_eq(tree(2, None, tree(1)), input2)
        input3 = None
        solution.flatten(input3)
        self.tree_eq(None, input3)
        input4 = tree(5)
        solution.flatten(input4)
        self.tree_eq(tree(5), input4)
