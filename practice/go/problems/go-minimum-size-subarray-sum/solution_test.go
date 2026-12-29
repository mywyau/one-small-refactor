package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 3, minSubArrayLen(11, []int{1, 2, 3, 4, 5}))
	expect(t, 1, minSubArrayLen(5, []int{5, 1}))
	expect(t, 0, minSubArrayLen(9, []int{1, 1, 1}))
	expect(t, 2, minSubArrayLen(8, []int{4, 4, 3}))
}
