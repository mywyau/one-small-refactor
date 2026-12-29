package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []int{-3, -3, 0, 4, 6}, values(sortList(chain(6, -3, 4, 0, -3))))
	expect(t, []int{1, 2}, values(sortList(chain(2, 1))))
	expect(t, []int{4}, values(sortList(chain(4))))
	expect(t, []int{}, values(sortList(nil)))
}
