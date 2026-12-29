package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 6, minimumTotal([][]int{[]int{3}, []int{2, 6}, []int{8, -1, 4}, []int{7, 2, 5, 1}}))
	expect(t, -9, minimumTotal([][]int{[]int{-9}}))
	expect(t, -3, minimumTotal([][]int{[]int{0}, []int{4, -3}, []int{2, 0, 9}}))
}
