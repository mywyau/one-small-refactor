package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{4, 2, 8, 6, 5}, values(reverseBetween(chain(4, 6, 8, 2, 5), 2, 4)))
	expect(t, []int{3, 2, 1}, values(reverseBetween(chain(1, 2, 3), 1, 3)))
	expect(t, []int{7}, values(reverseBetween(chain(7), 1, 1)))
	expect(t, []int{3, 4, 5}, values(reverseBetween(chain(3, 4, 5), 2, 2)))
}
