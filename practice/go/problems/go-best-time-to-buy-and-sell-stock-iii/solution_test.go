package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 11, maxProfit([]int{2, 7, 3, 9, 4}))
	expect(t, 0, maxProfit([]int{9, 8, 5, 1}))
	expect(t, 4, maxProfit([]int{1, 2, 3, 5}))
	expect(t, 10, maxProfit([]int{4, 2, 6, 1, 7}))
}
