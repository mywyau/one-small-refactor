package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "/var/run", simplifyPath("/var//logs/../run/./"))
	expect(t, "/", simplifyPath("/../../"))
	expect(t, "/a/.cache", simplifyPath("/a/.../../.cache/"))
	expect(t, "/a/b", simplifyPath("/a//b"))
}
