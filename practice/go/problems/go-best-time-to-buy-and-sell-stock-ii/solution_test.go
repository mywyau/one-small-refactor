package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 13, maxProfit([]int{2, 7, 3, 6, 4, 9}))
	expect(t, 4, maxProfit([]int{1, 2, 5}))
	expect(t, 0, maxProfit([]int{7, 5, 3}))
	expect(t, 0, maxProfit([]int{6}))
}
