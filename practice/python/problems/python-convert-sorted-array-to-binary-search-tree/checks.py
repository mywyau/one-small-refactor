from check_helpers import PracticeChecks
from models import TreeNode
from solution import Solution


def tree(value, left=None, right=None):
    return TreeNode(value, left, right)


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = [-7, -1, 2, 5, 9, 11, 20]
        check_balanced(self, input1, solution.sorted_array_to_bst(input1))
        input2 = [1, 3]
        check_balanced(self, input2, solution.sorted_array_to_bst(input2))
        input3 = [5]
        check_balanced(self, input3, solution.sorted_array_to_bst(input3))
        input4 = []
        check_balanced(self, input4, solution.sorted_array_to_bst(input4))

def check_balanced(checks, expected, root):
    values = []

    def height(node):
        if node is None:
            return 0
        left = height(node.left)
        values.append(node.val)
        right = height(node.right)
        checks.assertLessEqual(abs(left - right), 1)
        return 1 + max(left, right)

    height(root)
    checks.expect(expected, values)
