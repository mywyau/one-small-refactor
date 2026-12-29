package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "inter", longestCommonPrefix([]string{"interview", "internet", "internal"}))
	expect(t, "", longestCommonPrefix([]string{"abc", "xyz"}))
	expect(t, "same", longestCommonPrefix([]string{"same", "same"}))
	expect(t, "", longestCommonPrefix([]string{"", "empty"}))
}
