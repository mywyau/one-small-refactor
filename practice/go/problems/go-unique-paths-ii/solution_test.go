package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 2, uniquePathsWithObstacles([][]int{[]int{0, 0, 0}, []int{0, 1, 0}, []int{0, 0, 0}}))
	expect(t, 0, uniquePathsWithObstacles([][]int{[]int{1, 0}, []int{0, 0}}))
	expect(t, 0, uniquePathsWithObstacles([][]int{[]int{0, 0}, []int{0, 1}}))
	expect(t, 3, uniquePathsWithObstacles([][]int{[]int{0, 0, 0}, []int{0, 0, 0}}))
}
