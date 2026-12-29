package exercise

import "testing"

func TestSetOperations(t *testing.T) {
	values := NewRandomizedSet()
	expect(t, false, values.Remove(7))
	expect(t, true, values.Insert(7))
	expect(t, false, values.Insert(7))
	expect(t, 7, values.GetRandom())
	expect(t, true, values.Insert(-4))
	expect(t, true, values.Insert(9))
	draw := values.GetRandom()
	expect(t, true, draw == 7 || draw == -4 || draw == 9)
	expect(t, true, values.Remove(7))
	expect(t, true, values.Remove(9))
	expect(t, false, values.Remove(9))
	expect(t, -4, values.GetRandom())
	expect(t, true, values.Remove(-4))
	expect(t, true, values.Insert(9))
	expect(t, 9, values.GetRandom())
}
