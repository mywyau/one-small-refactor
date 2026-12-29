package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 2, findPeakElement([]int{1, 4, 8, 6, 3}))
	expect(t, 0, findPeakElement([]int{9, 5, 1}))
	expect(t, 2, findPeakElement([]int{2, 5, 10}))
	expect(t, 0, findPeakElement([]int{7}))
}
