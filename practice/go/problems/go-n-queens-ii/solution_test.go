package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 1, totalNQueens(1))
	expect(t, 0, totalNQueens(2))
	expect(t, 2, totalNQueens(4))
	expect(t, 10, totalNQueens(5))
	expect(t, 92, totalNQueens(8))
}
