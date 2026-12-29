package exercise

import "testing"

func TestIterator(t *testing.T) {
	iterator := NewBSTIterator(tree(7, leaf(3), tree(15, leaf(9), leaf(20))))
	for _, value := range []int{3, 7, 9, 15, 20} {
		expect(t, true, iterator.HasNext())
		expect(t, true, iterator.HasNext())
		expect(t, value, iterator.Next())
	}
	expect(t, false, iterator.HasNext())

	single := NewBSTIterator(leaf(-2))
	expect(t, true, single.HasNext())
	expect(t, -2, single.Next())
	expect(t, false, single.HasNext())
	expect(t, false, NewBSTIterator(nil).HasNext())
}
