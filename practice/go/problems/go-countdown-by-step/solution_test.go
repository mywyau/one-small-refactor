package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{8, 5, 2}, countdown(8, 3))
	expect(t, []int{6, 3, 0}, countdown(6, 3))
	expect(t, []int{0}, countdown(0, 4))
	expect(t, []int{4}, countdown(4, 9))
	expect(t, []int{3, 2, 1, 0}, countdown(3, 1))
}
