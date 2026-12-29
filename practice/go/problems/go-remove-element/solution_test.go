package exercise

import (
	"slices"
	"testing"
)

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := []int{2, 7, 2, 8, 0}
	length1 := removeElement(input1, 2)
	expect(t, 3, length1)
	slices.Sort(input1[:length1])
	expect(t, []int{0, 7, 8}, input1[:length1])
	input2 := []int{4, 4}
	length2 := removeElement(input2, 4)
	expect(t, 0, length2)
	slices.Sort(input2[:length2])
	expect(t, []int{}, input2[:length2])
	input3 := []int{}
	length3 := removeElement(input3, 1)
	expect(t, 0, length3)
	slices.Sort(input3[:length3])
	expect(t, []int{}, input3[:length3])
	input4 := []int{3}
	length4 := removeElement(input4, 9)
	expect(t, 1, length4)
	slices.Sort(input4[:length4])
	expect(t, []int{3}, input4[:length4])
}
