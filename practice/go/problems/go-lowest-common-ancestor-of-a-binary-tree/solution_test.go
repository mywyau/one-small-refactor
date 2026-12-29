package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := tree(9, tree(3, leaf(1), leaf(5)), tree(12, leaf(10), leaf(15)))
	expect(t, true, find(input1, 9) == lowestCommonAncestor(input1, find(input1, 1), find(input1, 15)))
	input2 := tree(9, tree(3, leaf(1), leaf(5)), tree(12, leaf(10), leaf(15)))
	expect(t, true, find(input2, 3) == lowestCommonAncestor(input2, find(input2, 3), find(input2, 5)))
	input3 := tree(1, nil, tree(2, nil, leaf(3)))
	expect(t, true, find(input3, 2) == lowestCommonAncestor(input3, find(input3, 2), find(input3, 3)))
}

func find(root *TreeNode, value int) *TreeNode {
	if root == nil || root.Val == value {
		return root
	}
	if left := find(root.Left, value); left != nil {
		return left
	}
	return find(root.Right, value)
}
