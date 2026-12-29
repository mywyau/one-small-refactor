package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, wordPattern("abba", "red blue blue red"))
	expect(t, false, wordPattern("abba", "red blue blue green"))
	expect(t, false, wordPattern("aaaa", "red blue blue red"))
	expect(t, false, wordPattern("ab", "red red"))
	expect(t, false, wordPattern("ab", "red"))
}
