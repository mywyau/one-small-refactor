package exercise

func maxPathSum(root *TreeNode) int {
	if root == nil {
		return 0
	}
	best := []int{root.Val}
	maxBranch(root, best)
	return best[0]
}

func maxBranch(root *TreeNode, best []int) int {
	if root == nil {
		return 0
	}
	left := max(0, maxBranch(root.Left, best))
	right := max(0, maxBranch(root.Right, best))
	best[0] = max(best[0], left+root.Val+right)
	return root.Val + max(left, right)
}
