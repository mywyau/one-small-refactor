package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := []int{-1, -1, -1, 0, 2, 2, 2, 7}
	length1 := removeDuplicates(input1)
	expect(t, 6, length1)
	expect(t, []int{-1, -1, 0, 2, 2, 7}, input1[:length1])
	input2 := []int{6, 6}
	length2 := removeDuplicates(input2)
	expect(t, 2, length2)
	expect(t, []int{6, 6}, input2[:length2])
	input3 := []int{}
	length3 := removeDuplicates(input3)
	expect(t, 0, length3)
	expect(t, []int{}, input3[:length3])
	input4 := []int{1, 2, 3}
	length4 := removeDuplicates(input4)
	expect(t, 3, length4)
	expect(t, []int{1, 2, 3}, input4[:length4])
}
