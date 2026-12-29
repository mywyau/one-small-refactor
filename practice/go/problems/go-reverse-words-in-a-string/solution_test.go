package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "speak then listen", reverseWords("  listen   then speak "))
	expect(t, "word", reverseWords("word"))
	expect(t, "second first", reverseWords("first   second"))
	expect(t, "c b a", reverseWords(" a b c "))
}
