package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "AEIBDFHJCG", convert("ABCDEFGHIJ", 3))
	expect(t, "AGBFCED", convert("ABCDEFG", 4))
	expect(t, "solo", convert("solo", 1))
	expect(t, "tiny", convert("tiny", 9))
}
