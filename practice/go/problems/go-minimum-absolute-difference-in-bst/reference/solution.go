package exercise

func getMinimumDifference(root *TreeNode) int {
	state := []int{0, 0, 2147483647}
	visit(root, state)
	return state[2]
}

func visit(nodeValue *TreeNode, state []int) {
	if nodeValue == nil {
		return
	}
	visit(nodeValue.Left, state)
	if state[0] == 1 {
		state[2] = min(state[2], nodeValue.Val-state[1])
	}
	state[0] = 1
	state[1] = nodeValue.Val
	visit(nodeValue.Right, state)
}
