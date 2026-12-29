package exercise

func buildTree(inorder []int, postorder []int) *TreeNode {
	positions := make(map[int]int)
	for index := 0; index < len(inorder); index++ {
		positions[inorder[index]] = index
	}
	return build(postorder, positions, 0, len(inorder), len(postorder))
}

func build(postorder []int, positions map[int]int, start int, end int, postEnd int) *TreeNode {
	if start >= end {
		return nil
	}
	value := postorder[postEnd-1]
	middle := positions[value]
	left := build(postorder, positions, start, middle, postEnd-(end-middle))
	right := build(postorder, positions, middle+1, end, postEnd-1)
	return &TreeNode{Val: value, Left: left, Right: right}
}
