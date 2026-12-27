package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	first := []int{1, 3, 7, 9}
	second := []int{2, 3, 9, 10}
	expect(t, 2, countSharedReadings(first, second))
	expect(t, []int{1, 3, 7, 9}, first)
	expect(t, []int{2, 3, 9, 10}, second)
	expect(t, 0, countSharedReadings([]int{}, []int{1, 2}))
	expect(t, 0, countSharedReadings([]int{1, 2}, []int{}))
	expect(t, 0, countSharedReadings([]int{1, 2}, []int{3, 4}))
	expect(t, 3, countSharedReadings([]int{-5, -2, 0, 4}, []int{-5, -3, 0, 3, 4}))
	expect(t, 1, countSharedReadings([]int{7}, []int{7}))
	expect(t, 1, countSharedReadings([]int{1, 2, 3}, []int{3}))
}
