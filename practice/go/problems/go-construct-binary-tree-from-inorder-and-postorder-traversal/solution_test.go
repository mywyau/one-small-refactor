package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	treeEq(t, tree(5, tree(2, leaf(-1), leaf(3)), leaf(8)), buildTree([]int{-1, 2, 3, 5, 8}, []int{-1, 3, 2, 8, 5}))
	treeEq(t, tree(3, tree(2, leaf(1), nil), nil), buildTree([]int{1, 2, 3}, []int{1, 2, 3}))
	treeEq(t, leaf(9), buildTree([]int{9}, []int{9}))
	treeEq(t, nil, buildTree([]int{}, []int{}))
}
