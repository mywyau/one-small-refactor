from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("/var/run", solution.simplify_path("/var//logs/../run/./"))
        self.expect("/", solution.simplify_path("/../../"))
        self.expect("/a/.cache", solution.simplify_path("/a/.../../.cache/"))
        self.expect("/a/b", solution.simplify_path("/a//b"))
