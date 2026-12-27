package exercise

func reorderList(head *ListNode) {
	if head == nil || head.Next == nil {
		return
	}
	slow := head
	fast := head
	for fast.Next != nil && fast.Next.Next != nil {
		slow = slow.Next
		fast = fast.Next.Next
	}
	second := slow.Next
	slow.Next = nil
	var reversedHalf *ListNode = nil
	for second != nil {
		nextNode := second.Next
		second.Next = reversedHalf
		reversedHalf = second
		second = nextNode
	}
	first := head
	for reversedHalf != nil && first != nil {
		firstNext := first.Next
		secondNext := reversedHalf.Next
		first.Next = reversedHalf
		reversedHalf.Next = firstNext
		first = firstNext
		reversedHalf = secondNext
	}
}
