package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 3, strStr("cababc", "abc"))
	expect(t, 4, strStr("mississippi", "issip"))
	expect(t, -1, strStr("aaaaa", "b"))
	expect(t, 0, strStr("test", ""))
	expect(t, 2, strStr("ababababca", "abababca"))
}
