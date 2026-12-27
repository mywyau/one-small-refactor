package exercise

import "math"

func isBalanced(root *TreeNode) bool {
	return height(root) >= 0
}

func height(root *TreeNode) int {
	if root == nil {
		return 0
	}
	left := height(root.Left)
	if left < 0 {
		return -1
	}
	right := height(root.Right)
	if right < 0 || int(math.Abs(float64(left-right))) > 1 {
		return -1
	}
	return 1 + max(left, right)
}
