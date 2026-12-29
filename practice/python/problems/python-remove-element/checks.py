from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = [2, 7, 2, 8, 0]
        length1 = solution.remove_element(input1, 2)
        self.expect(3, length1)
        self.expect([0, 7, 8], sorted(input1[:length1]))
        input2 = [4, 4]
        length2 = solution.remove_element(input2, 4)
        self.expect(0, length2)
        self.expect([], sorted(input2[:length2]))
        input3 = []
        length3 = solution.remove_element(input3, 1)
        self.expect(0, length3)
        self.expect([], sorted(input3[:length3]))
        input4 = [3]
        length4 = solution.remove_element(input4, 9)
        self.expect(1, length4)
        self.expect([3], sorted(input4[:length4]))
