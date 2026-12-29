package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{1, 2, 3, 5, 4, 3}, values(partition(chain(3, 5, 1, 4, 2, 3), 3)))
	expect(t, []int{2, 4}, values(partition(chain(4, 2), 3)))
	expect(t, []int{0}, values(partition(chain(0), 0)))
	expect(t, []int{}, values(partition(nil, 3)))
}
