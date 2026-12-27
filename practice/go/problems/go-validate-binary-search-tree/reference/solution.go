package exercise

func isValidBst(root *TreeNode) bool {
	return withinBounds(root, -2147483649, 2147483648)
}

func withinBounds(root *TreeNode, lower int64, upper int64) bool {
	if root == nil {
		return true
	}
	value := int64(root.Val)
	return lower < value && value < upper && withinBounds(root.Left, lower, value) && withinBounds(root.Right, value, upper)
}
