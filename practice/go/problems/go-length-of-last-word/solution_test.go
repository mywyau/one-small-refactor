package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 8, lengthOfLastWord("   one  small refactor  "))
	expect(t, 5, lengthOfLastWord("swift"))
	expect(t, 1, lengthOfLastWord("a b"))
	expect(t, 4, lengthOfLastWord("word   "))
}
