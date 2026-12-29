package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := []int{-4, -4, 0, 0, 0, 6}
	length1 := removeDuplicates(input1)
	expect(t, 3, length1)
	expect(t, []int{-4, 0, 6}, input1[:length1])
	input2 := []int{2, 2}
	length2 := removeDuplicates(input2)
	expect(t, 1, length2)
	expect(t, []int{2}, input2[:length2])
	input3 := []int{}
	length3 := removeDuplicates(input3)
	expect(t, 0, length3)
	expect(t, []int{}, input3[:length3])
	input4 := []int{1, 2, 3}
	length4 := removeDuplicates(input4)
	expect(t, 3, length4)
	expect(t, []int{1, 2, 3}, input4[:length4])
}
