package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 3, hIndex([]int{7, 1, 4, 0, 4}))
	expect(t, 1, hIndex([]int{1, 1, 3}))
	expect(t, 0, hIndex([]int{0, 0}))
	expect(t, 2, hIndex([]int{50, 60}))
}
