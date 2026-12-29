package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 6, countNodes(tree(1, tree(2, leaf(4), leaf(5)), tree(3, leaf(6), nil))))
	expect(t, 3, countNodes(tree(1, leaf(2), leaf(3))))
	expect(t, 2, countNodes(tree(2, leaf(1), nil)))
	expect(t, 0, countNodes(nil))
}
