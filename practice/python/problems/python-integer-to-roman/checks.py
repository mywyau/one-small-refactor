from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        self.expect("LVIII", solution.int_to_roman(58))
        self.expect("CMXLIV", solution.int_to_roman(944))
        self.expect("MMMCMXCIX", solution.int_to_roman(3999))
        self.expect("IV", solution.int_to_roman(4))
