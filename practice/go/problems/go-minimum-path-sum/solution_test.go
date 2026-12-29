package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 6, minPathSum([][]int{[]int{1, 8, 2}, []int{2, 1, 9}, []int{4, 1, 1}}))
	expect(t, 9, minPathSum([][]int{[]int{2, 4, 3}}))
	expect(t, 13, minPathSum([][]int{[]int{4}, []int{2}, []int{7}}))
	expect(t, 0, minPathSum([][]int{[]int{0}}))
}
