package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, isIsomorphic("paper", "title"))
	expect(t, false, isIsomorphic("foo", "bar"))
	expect(t, false, isIsomorphic("ab", "aa"))
	expect(t, false, isIsomorphic("a", "ax"))
}
