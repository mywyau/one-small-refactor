from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        near_array(self, [8.0, 0.125, 1.0, -1.0], solution.calc_equation([["a", "b"], ["b", "c"]], [2.0, 4.0], [["a", "c"], ["c", "a"], ["c", "c"], ["a", "missing"]]))
        near_array(self, [-1.0, 0.2], solution.calc_equation([["p", "q"], ["x", "y"]], [3.0, 5.0], [["p", "y"], ["y", "x"]]))

def near_array(checks, expected, actual):
    checks.expect(len(expected), len(actual))
    for want, got in zip(expected, actual):
        checks.near(want, got)
