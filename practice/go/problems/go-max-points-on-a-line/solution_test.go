package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 4, maxPoints([][]int{[]int{0, 0}, []int{2, 2}, []int{-2, -2}, []int{4, 4}, []int{1, 3}}))
	expect(t, 3, maxPoints([][]int{[]int{3, 0}, []int{3, 5}, []int{3, -6}, []int{4, 2}}))
	expect(t, 3, maxPoints([][]int{[]int{1, 4}, []int{5, 4}, []int{9, 4}, []int{3, 9}}))
	expect(t, 1, maxPoints([][]int{[]int{1, 1}}))
}
