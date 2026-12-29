from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect(42, solution.roman_to_int("XLII"))
        self.expect(444, solution.roman_to_int("CDXLIV"))
        self.expect(2026, solution.roman_to_int("MMXXVI"))
        self.expect(9, solution.roman_to_int("IX"))
        self.expect(3, solution.roman_to_int("III"))
