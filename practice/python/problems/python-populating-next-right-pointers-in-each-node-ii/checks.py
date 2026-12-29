from check_helpers import PracticeChecks
from models import NextTreeNode
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = nextTree(1, nextTree(2, None, nextTree(5)), nextTree(3, nextTree(6), nextTree(7)))
        check_links(self, input1, solution.connect(input1))
        input2 = nextTree(8)
        check_links(self, input2, solution.connect(input2))
        input3 = None
        check_links(self, input3, solution.connect(input3))
        input4 = nextTree(1, nextTree(2, nextTree(3), None), nextTree(4, None, nextTree(5)))
        check_links(self, input4, solution.connect(input4))

def nextTree(value, left=None, right=None):
    return NextTreeNode(value, left, right)


def check_links(checks, expected_root, result):
    checks.assertIs(result, expected_root)
    level = [] if result is None else [result]
    while level:
        next_level = []
        for index, node in enumerate(level):
            neighbour = level[index + 1] if index + 1 < len(level) else None
            checks.assertIs(node.next, neighbour)
            next_level.extend(child for child in (node.left, node.right) if child is not None)
        level = next_level
