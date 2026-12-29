package exercise

func flatten(root *TreeNode) {
	current := root
	for current != nil {
		if current.Left != nil {
			last := current.Left
			for last.Right != nil {
				last = last.Right
			}
			last.Right = current.Right
			current.Right = current.Left
			current.Left = nil
		}
		current = current.Right
	}
}
