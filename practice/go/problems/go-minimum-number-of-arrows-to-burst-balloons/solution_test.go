package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 2, findMinArrowShots([][]int{[]int{1, 4}, []int{4, 7}, []int{8, 10}}))
	expect(t, 2, findMinArrowShots([][]int{[]int{0, 9}, []int{2, 3}, []int{3, 4}, []int{7, 8}}))
	expect(t, 3, findMinArrowShots([][]int{[]int{1, 2}, []int{3, 4}, []int{5, 6}}))
	expect(t, 0, findMinArrowShots([][]int{}))
}
