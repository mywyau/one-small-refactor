package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	anyOrder(t, [][]int{[]int{1, 2}, []int{1, 3}, []int{1, 4}, []int{2, 3}, []int{2, 4}, []int{3, 4}}, combine(4, 2))
	anyOrder(t, [][]int{[]int{1, 2, 3}}, combine(3, 3))
	anyOrder(t, [][]int{[]int{1}, []int{2}, []int{3}}, combine(3, 1))
}
