package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, canConstruct("aab", "baca"))
	expect(t, false, canConstruct("aa", "bac"))
	expect(t, true, canConstruct("abc", "cba"))
	expect(t, true, canConstruct("", "word"))
}
