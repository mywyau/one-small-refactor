package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := []int{-7, -1, 2, 5, 9, 11, 20}
	checkBalanced(t, input1, sortedArrayToBST(input1))
	input2 := []int{1, 3}
	checkBalanced(t, input2, sortedArrayToBST(input2))
	input3 := []int{5}
	checkBalanced(t, input3, sortedArrayToBST(input3))
	input4 := []int{}
	checkBalanced(t, input4, sortedArrayToBST(input4))
}

func checkBalanced(t *testing.T, expected []int, root *TreeNode) {
	t.Helper()
	values := []int{}
	var height func(*TreeNode) int
	height = func(node *TreeNode) int {
		if node == nil {
			return 0
		}
		left := height(node.Left)
		values = append(values, node.Val)
		right := height(node.Right)
		if max(left, right)-min(left, right) > 1 {
			t.Fatal("Tree must be height-balanced")
		}
		return max(left, right) + 1
	}
	height(root)
	expect(t, expected, values)
}
