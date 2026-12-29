package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "LVIII", intToRoman(58))
	expect(t, "CMXLIV", intToRoman(944))
	expect(t, "MMMCMXCIX", intToRoman(3999))
	expect(t, "IV", intToRoman(4))
}
