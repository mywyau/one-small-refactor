package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, isSymmetric(nil))
	expect(t, true, isSymmetric(tree(1, tree(3, leaf(7), leaf(8)), tree(3, leaf(8), leaf(7)))))
	expect(t, false, isSymmetric(tree(1, tree(2, nil, leaf(3)), tree(2, nil, leaf(3)))))
	expect(t, false, isSymmetric(tree(4, leaf(2), leaf(1))))
}
