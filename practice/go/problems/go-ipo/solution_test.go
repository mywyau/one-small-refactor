package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 7, findMaximizedCapital(2, 0, []int{2, 5, 8}, []int{0, 1, 7}))
	expect(t, 0, findMaximizedCapital(3, 0, []int{3, 4}, []int{1, 2}))
	expect(t, 20, findMaximizedCapital(2, 3, []int{8, 5, 9}, []int{2, 3, 4}))
	expect(t, 2, findMaximizedCapital(1, 2, []int{0, 7}, []int{0, 4}))
}
