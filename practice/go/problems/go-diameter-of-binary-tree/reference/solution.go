package exercise

func diameterOfBinaryTree(root *TreeNode) int {
	longest := make([]int, 1)
	height(root, longest)
	return longest[0]
}

func height(root *TreeNode, longest []int) int {
	if root == nil {
		return 0
	}
	left := height(root.Left, longest)
	right := height(root.Right, longest)
	longest[0] = max(longest[0], left+right)
	return 1 + max(left, right)
}
