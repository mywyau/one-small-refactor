package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, "stop", trafficAction("red"))
	expect(t, "wait", trafficAction("yellow"))
	expect(t, "go", trafficAction("green"))
	expect(t, "unknown", trafficAction("GREEN"))
	expect(t, "unknown", trafficAction(""))
}
