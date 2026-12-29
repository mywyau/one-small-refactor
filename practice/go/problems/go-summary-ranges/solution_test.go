package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []string{"-3->-2", "0->1", "5"}, summaryRanges([]int{-3, -2, 0, 1, 5}))
	expect(t, []string{"7"}, summaryRanges([]int{7}))
	expect(t, []string{}, summaryRanges([]int{}))
	expect(t, []string{"-2147483648", "2147483647"}, summaryRanges([]int{-2147483648, 2147483647}))
}
