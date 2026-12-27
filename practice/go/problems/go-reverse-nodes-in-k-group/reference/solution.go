package exercise

func reverseKGroup(head *ListNode, k int) *ListNode {
	dummy := &ListNode{Val: 0}
	dummy.Next = head
	previousGroup := dummy
	for previousGroup.Next != nil {
		last := previousGroup
		var count int = 0
		for count < k && last != nil {
			last = last.Next
			count += 1
		}
		if last == nil {
			return dummy.Next
		}
		nextGroup := last.Next
		first := previousGroup.Next
		current := first
		reversedPart := nextGroup
		for current != nextGroup && current != nil {
			following := current.Next
			current.Next = reversedPart
			reversedPart = current
			current = following
		}
		previousGroup.Next = last
		previousGroup = first
	}
	return dummy.Next
}
