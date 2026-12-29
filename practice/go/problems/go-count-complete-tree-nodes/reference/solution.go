package exercise

func countNodes(root *TreeNode) int {
	if root == nil {
		return 0
	}
	left := root
	right := root
	var leftDepth int = 0
	var rightDepth int = 0
	for left != nil {
		leftDepth += 1
		left = left.Left
	}
	for right != nil {
		rightDepth += 1
		right = right.Right
	}
	if leftDepth == rightDepth {
		return 1<<leftDepth - 1
	}
	return 1 + countNodes(root.Left) + countNodes(root.Right)
}
