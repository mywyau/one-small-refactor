package exercise

func connect(root *NextTreeNode) *NextTreeNode {
	level := root
	if level != nil {
		level.Next = nil
	}
	for level != nil {
		dummy := &NextTreeNode{Val: 0}
		tail := dummy
		current := level
		for current != nil {
			if current.Left != nil {
				tail.Next = current.Left
				tail = current.Left
			}
			if current.Right != nil {
				tail.Next = current.Right
				tail = current.Right
			}
			current = current.Next
		}
		tail.Next = nil
		level = dummy.Next
	}
	return root
}
