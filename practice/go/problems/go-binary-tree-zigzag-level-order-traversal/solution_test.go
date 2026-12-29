package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, [][]int{[]int{4}, []int{7, 2}, []int{1, 3, 5, 9}}, zigzagLevelOrder(tree(4, tree(2, leaf(1), leaf(3)), tree(7, leaf(5), leaf(9)))))
	expect(t, [][]int{[]int{1}, []int{2}, []int{3, 4}}, zigzagLevelOrder(tree(1, nil, tree(2, leaf(3), leaf(4)))))
	expect(t, [][]int{}, zigzagLevelOrder(nil))
	expect(t, [][]int{[]int{8}}, zigzagLevelOrder(leaf(8)))
}
