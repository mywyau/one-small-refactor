const { test } = require("node:test");
const { expect } = require("./check-helpers.cjs");
const { Solution } = require("./solution.js");

test("merges the sorted values into nums1", () => {
  const cases = [
    [[-3, 2, 2, 0, 0], 3, [-1, 2], 2, [-3, -1, 2, 2, 2]],
    [[0, 0, 0], 0, [-2, 0, 4], 3, [-2, 0, 4]],
    [[-4, 0, 7], 3, [], 0, [-4, 0, 7]],
    [[5, 8, 0, 0], 2, [1, 2], 2, [1, 2, 5, 8]],
    [[-2, 0, 0, 0], 2, [0, 5], 2, [-2, 0, 0, 5]],
  ];
  for (const [nums1, m, nums2, n, expected] of cases) {
    new Solution().merge(nums1, m, nums2, n);
    expect(expected, nums1);
  }
});
