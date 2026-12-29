package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 2, minMutation("AACCGGTT", "AAACGGTA", []string{"AACCGGTA", "AAACGGTA"}))
	expect(t, -1, minMutation("AAAAAAAA", "CCCCCCCC", []string{"CAAAAAAA", "CCAAAAAA"}))
	expect(t, 1, minMutation("AACCGGTT", "AACCGGTA", []string{"AACCGGTA"}))
	expect(t, -1, minMutation("AAAACCCC", "CCCCCCCC", []string{"AAAACCCA"}))
}
