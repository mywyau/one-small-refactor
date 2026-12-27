package exercise

func copyRandomList(head *RandomNode) *RandomNode {
	copies := make(map[*RandomNode]*RandomNode)
	current := head
	for current != nil {
		copies[current] = &RandomNode{Val: current.Val}
		current = current.Next
	}
	current = head
	for current != nil {
		copy := copies[current]
		if copy != nil {
			copy.Next = copies[current.Next]
			copy.Random = copies[current.Random]
		}
		current = current.Next
	}
	return copies[head]
}
