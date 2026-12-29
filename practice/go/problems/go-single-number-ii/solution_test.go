package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, -5, singleNumber([]int{2, 7, 7, 2, 2, 7, -5}))
	expect(t, 6, singleNumber([]int{4, 4, 4, 6}))
	expect(t, 0, singleNumber([]int{-1, -1, -1, 0}))
	expect(t, 9, singleNumber([]int{9}))
}
