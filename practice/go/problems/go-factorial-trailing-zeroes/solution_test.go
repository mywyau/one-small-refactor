package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 0, trailingZeroes(0))
	expect(t, 1, trailingZeroes(8))
	expect(t, 7, trailingZeroes(30))
	expect(t, 31, trailingZeroes(125))
}
