from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)))
        self.expect(True, find(input1, 9) is solution.lowest_common_ancestor(input1, find(input1, 1), find(input1, 15)))
        input2 = tree(9, tree(3, tree(1), tree(5)), tree(12, tree(10), tree(15)))
        self.expect(True, find(input2, 3) is solution.lowest_common_ancestor(input2, find(input2, 3), find(input2, 5)))
        input3 = tree(1, None, tree(2, None, tree(3)))
        self.expect(True, find(input3, 2) is solution.lowest_common_ancestor(input3, find(input3, 2), find(input3, 3)))

def find(root, value):
    if root is None or root.val == value:
        return root
    return find(root.left, value) or find(root.right, value)
