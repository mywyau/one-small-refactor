from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_examples_and_edge_cases(self):
        solution = Solution()
        input1 = [[0, 1, 0], [0, 1, 0], [0, 1, 0]]
        solution.game_of_life(input1)
        self.expect([[0, 0, 0], [1, 1, 1], [0, 0, 0]], input1)
        input2 = [[1, 1], [1, 1]]
        solution.game_of_life(input2)
        self.expect([[1, 1], [1, 1]], input2)
        input3 = [[1]]
        solution.game_of_life(input3)
        self.expect([[0]], input3)
        input4 = [[1, 0], [1, 1]]
        solution.game_of_life(input4)
        self.expect([[1, 1], [1, 1]], input4)
