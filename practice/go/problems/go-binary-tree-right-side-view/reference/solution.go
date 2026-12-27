package exercise

func rightSideView(root *TreeNode) []int {
	return collect(root, 0, []int{})
}

func collect(root *TreeNode, depth int, resultInput []int) []int {
	result := resultInput
	if root == nil {
		return result
	}
	if depth == len(result) {
		result = append(result, root.Val)
	}
	result = collect(root.Right, depth+1, result)
	return collect(root.Left, depth+1, result)
}
