package exercise

func reverseBetween(head *ListNode, left int, right int) *ListNode {
	dummy := &ListNode{Val: 0, Next: head}
	before := dummy
	for step := 1; step < left; step++ {
		before = before.Next
	}
	tail := before.Next
	for step := left; step < right; step++ {
		moved := tail.Next
		tail.Next = moved.Next
		moved.Next = before.Next
		before.Next = moved
	}
	return dummy.Next
}
