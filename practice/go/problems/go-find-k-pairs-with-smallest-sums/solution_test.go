package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	anyOrder(t, [][]int{[]int{1, 2}, []int{1, 4}, []int{5, 2}}, kSmallestPairs([]int{1, 5, 9}, []int{2, 4, 10}, 3))
	anyOrder(t, [][]int{[]int{1, 0}, []int{1, 0}}, kSmallestPairs([]int{1, 1, 2}, []int{0, 3}, 2))
	anyOrder(t, [][]int{[]int{-2, -1}, []int{-2, 3}, []int{2, -1}, []int{2, 3}}, kSmallestPairs([]int{-2, 2}, []int{-1, 3}, 4))
}
