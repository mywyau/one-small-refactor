package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 42, romanToInt("XLII"))
	expect(t, 444, romanToInt("CDXLIV"))
	expect(t, 2026, romanToInt("MMXXVI"))
	expect(t, 9, romanToInt("IX"))
	expect(t, 3, romanToInt("III"))
}
