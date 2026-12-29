package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 0, mySqrt(0))
	expect(t, 3, mySqrt(15))
	expect(t, 4, mySqrt(16))
	expect(t, 46340, mySqrt(2147483647))
	expect(t, 1, mySqrt(1))
}
