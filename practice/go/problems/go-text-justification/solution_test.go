package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []string{"go    slow", "and steady"}, fullJustify([]string{"go", "slow", "and", "steady"}, 10))
	expect(t, []string{"a  b c", "long  "}, fullJustify([]string{"a", "b", "c", "long"}, 6))
	expect(t, []string{"alone", "a    "}, fullJustify([]string{"alone", "a"}, 5))
	expect(t, []string{"one two   "}, fullJustify([]string{"one", "two"}, 10))
}
