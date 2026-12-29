package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{6, 7, 3, 4, 5}, values(rotateRight(chain(3, 4, 5, 6, 7), 2)))
	expect(t, []int{3, 1, 2}, values(rotateRight(chain(1, 2, 3), 4)))
	expect(t, []int{9}, values(rotateRight(chain(9), 0)))
	expect(t, []int{}, values(rotateRight(nil, 13)))
}
