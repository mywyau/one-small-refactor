package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 455, sumNumbers(tree(2, tree(1, leaf(7), leaf(5)), leaf(3))))
	expect(t, 3, sumNumbers(tree(0, leaf(1), leaf(2))))
	expect(t, 7, sumNumbers(leaf(7)))
	expect(t, 0, sumNumbers(nil))
}
