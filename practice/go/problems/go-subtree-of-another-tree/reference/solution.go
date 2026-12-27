package exercise

func isSubtree(root *TreeNode, subRoot *TreeNode) bool {
	if subRoot == nil {
		return true
	}
	if root == nil {
		return false
	}
	return sameTree(root, subRoot) || isSubtree(root.Left, subRoot) || isSubtree(root.Right, subRoot)
}

func sameTree(first *TreeNode, second *TreeNode) bool {
	if first == nil || second == nil {
		return first == second
	}
	return first.Val == second.Val && sameTree(first.Left, second.Left) && sameTree(first.Right, second.Right)
}
