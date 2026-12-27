package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 3, completeRows(8))
	expect(t, 0, completeRows(0))
	expect(t, 1, completeRows(1))
	expect(t, 1, completeRows(2))
	expect(t, 2, completeRows(3))
	expect(t, 3, completeRows(6))
	expect(t, 140, completeRows(9999))
}
