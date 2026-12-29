package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, 1, getMinimumDifference(tree(7, tree(3, leaf(1), leaf(6)), leaf(11))))
	expect(t, 3, getMinimumDifference(tree(4, leaf(1), leaf(10))))
	expect(t, 5, getMinimumDifference(tree(8, nil, leaf(13))))
	expect(t, 1, getMinimumDifference(tree(2, leaf(1), nil)))
}
