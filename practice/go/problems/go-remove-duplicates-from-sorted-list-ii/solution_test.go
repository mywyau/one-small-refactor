package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{2, 4}, values(deleteDuplicates(chain(1, 1, 2, 3, 3, 4))))
	expect(t, []int{}, values(deleteDuplicates(chain(2, 2, 2))))
	expect(t, []int{1, 2, 3}, values(deleteDuplicates(chain(1, 2, 3))))
	expect(t, []int{1, 3}, values(deleteDuplicates(chain(1, 2, 2, 3, 4, 4))))
}
