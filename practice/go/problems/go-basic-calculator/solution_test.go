package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 3, calculate("7 - (2 + (3 - 1))"))
	expect(t, 15, calculate("-(2-5)+12"))
	expect(t, 0, calculate("1-(-2+3)"))
	expect(t, 123, calculate(" 123 "))
	expect(t, -4, calculate("0-12+8"))
}
