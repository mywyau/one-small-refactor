package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 4, rangeBitwiseAnd(5, 7))
	expect(t, 0, rangeBitwiseAnd(0, 0))
	expect(t, 0, rangeBitwiseAnd(1, 2147483647))
	expect(t, 12, rangeBitwiseAnd(12, 15))
	expect(t, 16, rangeBitwiseAnd(16, 16))
}
