package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := [][]int{[]int{0, 1, 0}, []int{0, 1, 0}, []int{0, 1, 0}}
	gameOfLife(input1)
	expect(t, [][]int{[]int{0, 0, 0}, []int{1, 1, 1}, []int{0, 0, 0}}, input1)
	input2 := [][]int{[]int{1, 1}, []int{1, 1}}
	gameOfLife(input2)
	expect(t, [][]int{[]int{1, 1}, []int{1, 1}}, input2)
	input3 := [][]int{[]int{1}}
	gameOfLife(input3)
	expect(t, [][]int{[]int{0}}, input3)
	input4 := [][]int{[]int{1, 0}, []int{1, 1}}
	gameOfLife(input4)
	expect(t, [][]int{[]int{1, 1}, []int{1, 1}}, input4)
}
