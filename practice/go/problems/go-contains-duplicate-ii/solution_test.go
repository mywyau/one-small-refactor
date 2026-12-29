package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, containsNearbyDuplicate([]int{2, 9, 2, 3}, 2))
	expect(t, false, containsNearbyDuplicate([]int{1, 2, 3, 1}, 2))
	expect(t, true, containsNearbyDuplicate([]int{1, 0, 1, 1}, 1))
	expect(t, false, containsNearbyDuplicate([]int{6, 6}, 0))
}
