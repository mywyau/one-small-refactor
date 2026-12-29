package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 10, maxSubarraySumCircular([]int{5, -3, 5}))
	expect(t, -2, maxSubarraySumCircular([]int{-4, -2, -8}))
	expect(t, 3, maxSubarraySumCircular([]int{1, -2, 3, -2}))
	expect(t, 4, maxSubarraySumCircular([]int{4}))
}
