from check_helpers import PracticeChecks
from solution import Solution


class Checks(PracticeChecks):
    def test_merges_in_place(self):
        cases = [
            ([-3, 2, 2, 0, 0], 3, [-1, 2], 2, [-3, -1, 2, 2, 2]),
            ([0, 0, 0], 0, [-2, 0, 4], 3, [-2, 0, 4]),
            ([-4, 0, 7], 3, [], 0, [-4, 0, 7]),
            ([5, 8, 0, 0], 2, [1, 2], 2, [1, 2, 5, 8]),
            ([-2, 0, 0, 0], 2, [0, 5], 2, [-2, 0, 0, 5]),
        ]
        for nums1, m, nums2, n, expected in cases:
            with self.subTest(nums1=nums1, nums2=nums2):
                Solution().merge(nums1, m, nums2, n)
                self.expect(expected, nums1)
