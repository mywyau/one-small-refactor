package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := []int{4, -1, 2, 7, 9}
	rotate(input1, 2)
	expect(t, []int{7, 9, 4, -1, 2}, input1)
	input2 := []int{8, 5, 1}
	rotate(input2, 4)
	expect(t, []int{1, 8, 5}, input2)
	input3 := []int{3, 9}
	rotate(input3, 0)
	expect(t, []int{3, 9}, input3)
	input4 := []int{}
	rotate(input4, 8)
	expect(t, []int{}, input4)
}
