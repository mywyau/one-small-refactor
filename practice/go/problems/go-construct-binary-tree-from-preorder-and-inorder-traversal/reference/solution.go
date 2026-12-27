package exercise

func buildTree(preorder []int, inorder []int) *TreeNode {
	positions := make(map[int]int)
	for index := 0; index < len(inorder); index++ {
		positions[inorder[index]] = index
	}
	return build(preorder, positions, 0, 0, len(inorder))
}

func build(preorder []int, positions map[int]int, start int, left int, right int) *TreeNode {
	if left >= right {
		return nil
	}
	value := preorder[start]
	index := positions[value]
	root := &TreeNode{Val: value}
	root.Left = build(preorder, positions, start+1, left, index)
	root.Right = build(preorder, positions, start+1+index-left, index+1, right)
	return root
}
