package exercise

func lowestCommonAncestor(root *TreeNode, p *TreeNode, q *TreeNode) *TreeNode {
	if p == nil || q == nil {
		return nil
	}
	low := min(p.Val, q.Val)
	high := max(p.Val, q.Val)
	current := root
	for current != nil {
		if current.Val < low {
			current = current.Right
		} else if current.Val > high {
			current = current.Left
		} else {
			return current
		}
	}
	return nil
}
