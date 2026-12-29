package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 5, majorityElement([]int{5, 8, 5, 6, 5, 5, 9}))
	expect(t, -3, majorityElement([]int{-3}))
	expect(t, 2, majorityElement([]int{1, 2, 2}))
	expect(t, 4, majorityElement([]int{4, 4, 1, 1, 4}))
}
