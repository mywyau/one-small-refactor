package exercise

func rotateRight(head *ListNode, k int) *ListNode {
	if head == nil {
		return nil
	}
	tail := head
	var length int = 1
	for tail.Next != nil {
		tail = tail.Next
		length += 1
	}
	shift := k % length
	if shift == 0 {
		return head
	}
	tail.Next = head
	newTail := head
	for step := 1; step < length-shift; step++ {
		newTail = newTail.Next
	}
	result := newTail.Next
	newTail.Next = nil
	return result
}
