package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 4, maximalSquare([][]byte{[]byte{'1', '1', '0'}, []byte{'1', '1', '1'}, []byte{'0', '1', '1'}}))
	expect(t, 0, maximalSquare([][]byte{[]byte{'0', '0'}}))
	expect(t, 9, maximalSquare([][]byte{[]byte{'1', '1', '1'}, []byte{'1', '1', '1'}, []byte{'1', '1', '1'}}))
	expect(t, 1, maximalSquare([][]byte{[]byte{'1'}}))
}
