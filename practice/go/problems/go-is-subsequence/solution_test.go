package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, isSubsequence("acd", "abcde"))
	expect(t, false, isSubsequence("aec", "abcde"))
	expect(t, true, isSubsequence("", "sample"))
	expect(t, false, isSubsequence("aaa", "aa"))
}
