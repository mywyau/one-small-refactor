package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, hasPathSum(tree(4, tree(2, leaf(1), nil), tree(7, leaf(-3), nil)), 7))
	expect(t, false, hasPathSum(tree(4, tree(2, leaf(1), nil), tree(7, leaf(-3), nil)), 6))
	expect(t, false, hasPathSum(nil, 0))
	expect(t, true, hasPathSum(tree(-2, nil, leaf(-3)), -5))
}
