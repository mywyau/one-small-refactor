package exercise

func goodNodes(root *TreeNode) int {
	if root == nil {
		return 0
	}
	return countGood(root, root.Val)
}

func countGood(root *TreeNode, highest int) int {
	if root == nil {
		return 0
	}
	var count int = 0
	if root.Val >= highest {
		count = 1
	}
	nextHighest := max(highest, root.Val)
	return count + countGood(root.Left, nextHighest) + countGood(root.Right, nextHighest)
}
