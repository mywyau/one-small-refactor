package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := tree(4, tree(2, leaf(1), leaf(3)), tree(6, nil, leaf(7)))
	flatten(input1)
	treeEq(t, tree(4, nil, tree(2, nil, tree(1, nil, tree(3, nil, tree(6, nil, leaf(7)))))), input1)
	input2 := tree(2, leaf(1), nil)
	flatten(input2)
	treeEq(t, tree(2, nil, leaf(1)), input2)
	var input3 *TreeNode
	flatten(input3)
	treeEq(t, nil, input3)
	input4 := leaf(5)
	flatten(input4)
	treeEq(t, leaf(5), input4)
}
