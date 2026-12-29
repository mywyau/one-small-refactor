from check_helpers import PracticeChecks
from models import QuadNode
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        quad_eq(self, QuadNode(False, True), solution.construct([[0]]))
        quad_eq(self, QuadNode(True, True), solution.construct([[1, 1], [1, 1]]))
        quad_eq(self, QuadNode(False, False, QuadNode(False, True), QuadNode(True, True), QuadNode(True, True), QuadNode(False, True)), solution.construct([[0, 1], [1, 0]]))
        quad_eq(self, QuadNode(False, False, QuadNode(True, True), QuadNode(False, True), QuadNode(True, True), QuadNode(True, True)), solution.construct([[1, 1, 0, 0], [1, 1, 0, 0], [1, 1, 1, 1], [1, 1, 1, 1]]))

def quad_eq(checks, expected, actual):
    if expected is None or actual is None:
        checks.expect(expected, actual)
        return
    checks.expect(expected.isLeaf, actual.isLeaf)
    if expected.isLeaf:
        checks.expect(expected.val, actual.val)
    for corner in ("topLeft", "topRight", "bottomLeft", "bottomRight"):
        quad_eq(checks, getattr(expected, corner), getattr(actual, corner))
