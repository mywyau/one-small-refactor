package exercise

import "testing"

func TestTypedHistories(t *testing.T) {
	var events History[string]
	var scores History[int]
	expect(t, 0, events.Size())
	expect(t, 0, scores.Size())

	events.Add("opened")
	scores.Add(7)
	events.Add("saved")
	events.Add("saved")
	scores.Add(-2)

	var firstEvent string = events.Get(0)
	var lastScore int = scores.Get(1)
	expect(t, "opened", firstEvent)
	expect(t, "saved", events.Get(1))
	expect(t, "saved", events.Get(2))
	expect(t, 7, scores.Get(0))
	expect(t, -2, lastScore)
	expect(t, 3, events.Size())
	expect(t, 2, scores.Size())
}
