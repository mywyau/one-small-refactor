package exercise

func sumNumbers(root *TreeNode) int {
	return sumPaths(root, 0)
}

func sumPaths(root *TreeNode, prefixValue int) int {
	if root == nil {
		return 0
	}
	value := 10*prefixValue + root.Val
	if root.Left == nil && root.Right == nil {
		return value
	}
	return sumPaths(root.Left, value) + sumPaths(root.Right, value)
}
