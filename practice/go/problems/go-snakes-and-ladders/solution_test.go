package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 1, snakesAndLadders([][]int{[]int{-1, -1, -1}, []int{-1, -1, -1}, []int{-1, 9, -1}}))
	expect(t, 2, snakesAndLadders([][]int{[]int{-1, -1, -1}, []int{-1, -1, -1}, []int{-1, -1, -1}}))
	expect(t, 1, snakesAndLadders([][]int{[]int{-1, 1}, []int{1, -1}}))
	expect(t, -1, snakesAndLadders([][]int{[]int{1, 1, -1}, []int{1, 1, 1}, []int{-1, 1, 1}}))
}
