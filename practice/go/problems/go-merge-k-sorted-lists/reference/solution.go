package exercise

import "slices"

func mergeKLists(lists []*ListNode) *ListNode {
	if len(lists) == 0 {
		return nil
	}
	merged := slices.Clone(lists)
	var width int = 1
	for width < len(merged) {
		var index int = 0
		for index+width < len(merged) {
			merged[index] = mergePair(merged[index], merged[index+width])
			index += width * 2
		}
		width *= 2
	}
	return merged[0]
}

func mergePair(left *ListNode, right *ListNode) *ListNode {
	dummy := &ListNode{Val: 0}
	tail := dummy
	first := left
	second := right
	for first != nil && second != nil {
		if first.Val <= second.Val {
			tail.Next = first
			first = first.Next
		} else {
			tail.Next = second
			second = second.Next
		}
		tail = tail.Next
	}
	if first != nil {
		tail.Next = first
	} else {
		tail.Next = second
	}
	return dummy.Next
}
