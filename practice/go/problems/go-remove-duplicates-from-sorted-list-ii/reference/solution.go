package exercise

func deleteDuplicates(head *ListNode) *ListNode {
	dummy := &ListNode{Val: 0, Next: head}
	tail := dummy
	current := head
	for current != nil {
		last := current
		for last.Next != nil && last.Next.Val == current.Val {
			last = last.Next
		}
		if current == last {
			tail.Next = current
			tail = current
		}
		current = last.Next
	}
	tail.Next = nil
	return dummy.Next
}
