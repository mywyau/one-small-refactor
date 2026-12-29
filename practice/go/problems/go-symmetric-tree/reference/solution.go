package exercise

func isSymmetric(root *TreeNode) bool {
	return root == nil || mirror(root.Left, root.Right)
}

func mirror(left *TreeNode, right *TreeNode) bool {
	if left == nil || right == nil {
		return left == right
	}
	return left.Val == right.Val && mirror(left.Left, right.Right) && mirror(left.Right, right.Left)
}
