package exercise

func addTwoNumbers(l1 *ListNode, l2 *ListNode) *ListNode {
	dummy := &ListNode{Val: 0}
	tail := dummy
	first := l1
	second := l2
	var carry int = 0
	for first != nil || second != nil || carry != 0 {
		total := carry
		if first != nil {
			total += first.Val
			first = first.Next
		}
		if second != nil {
			total += second.Val
			second = second.Next
		}
		tail.Next = &ListNode{Val: total % 10}
		tail = tail.Next
		carry = total / 10
	}
	return dummy.Next
}
