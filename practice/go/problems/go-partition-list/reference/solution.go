package exercise

func partition(head *ListNode, x int) *ListNode {
	low := &ListNode{Val: 0}
	high := &ListNode{Val: 0}
	lowTail := low
	highTail := high
	current := head
	for current != nil {
		if current.Val < x {
			lowTail.Next = current
			lowTail = current
		} else {
			highTail.Next = current
			highTail = current
		}
		current = current.Next
	}
	highTail.Next = nil
	lowTail.Next = high.Next
	return low.Next
}
