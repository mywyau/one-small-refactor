package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{1, 3}, searchRange([]int{2, 4, 4, 4, 7}, 4))
	expect(t, []int{-1, -1}, searchRange([]int{2, 4, 7}, 6))
	expect(t, []int{-1, -1}, searchRange([]int{}, 5))
	expect(t, []int{1, 2}, searchRange([]int{0, 2147483647, 2147483647}, 2147483647))
}
