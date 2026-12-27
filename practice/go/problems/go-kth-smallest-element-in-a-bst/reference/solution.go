package exercise

func kthSmallest(root *TreeNode, k int) int {
	remaining := []int{k}
	result := selectNode(root, remaining)
	if result == nil {
		return 0
	}
	return result.Val
}

func selectNode(root *TreeNode, remaining []int) *TreeNode {
	if root == nil {
		return nil
	}
	left := selectNode(root.Left, remaining)
	if left != nil {
		return left
	}
	remaining[0] -= 1
	if remaining[0] == 0 {
		return root
	}
	return selectNode(root.Right, remaining)
}
