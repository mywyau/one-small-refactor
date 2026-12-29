package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 11, maxProfit(2, []int{2, 7, 3, 9, 4}))
	expect(t, 7, maxProfit(1, []int{2, 7, 3, 9, 4}))
	expect(t, 10, maxProfit(9, []int{4, 2, 6, 1, 7}))
	expect(t, 0, maxProfit(0, []int{2, 8}))
	expect(t, 0, maxProfit(2, []int{6}))
}
