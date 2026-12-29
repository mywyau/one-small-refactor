package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 0, countEntries([]string{}))
	expect(t, 0, countEntries([]string{"push", "push"}))
	expect(t, 1, countEntries([]string{"coin", "coin", "push", "push"}))
	expect(t, 2, countEntries([]string{"coin", "push", "coin", "push"}))
	expect(t, 1, countEntries([]string{"coin", "push", "push", "coin", "reset", "push"}))
	expect(t, 1, countEntries([]string{"coin", "noise", "push"}))
}
