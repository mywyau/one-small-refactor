package exercise

import "slices"

func isNStraightHand(hand []int, groupSize int) bool {
	if groupSize <= 0 || len(hand)%groupSize != 0 {
		return false
	}
	values := slices.Clone(hand)
	slices.Sort(values)
	frequency := make(map[int]int)
	for _, value := range values {
		frequency[value] = frequency[value] + 1
	}
	for _, first := range values {
		if frequency[first] > 0 {
			for offset := 0; offset < groupSize; offset++ {
				value := first + offset
				available := frequency[value]
				if available == 0 {
					return false
				}
				frequency[value] = available - 1
			}
		}
	}
	return true
}
