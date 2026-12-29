package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "10001", addBinary("1011", "110"))
	expect(t, "0", addBinary("0", "0"))
	expect(t, "1000", addBinary("111", "1"))
	expect(t, "111", addBinary("101", "10"))
}
