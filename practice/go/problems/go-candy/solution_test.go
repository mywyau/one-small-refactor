package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 7, candy([]int{1, 4, 3, 2}))
	expect(t, 3, candy([]int{3, 3, 3}))
	expect(t, 9, candy([]int{5, 2, 1, 4, 3}))
	expect(t, 1, candy([]int{7}))
}
