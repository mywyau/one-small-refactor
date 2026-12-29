package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 2, searchInsert([]int{2, 4, 7, 9}, 7))
	expect(t, 2, searchInsert([]int{2, 4, 7, 9}, 5))
	expect(t, 0, searchInsert([]int{2, 4, 7, 9}, 1))
	expect(t, 4, searchInsert([]int{2, 4, 7, 9}, 12))
}
