package exercise

func higher[T any](first, second T, compare func(left T, right T) int) T {
	if compare(first, second) >= 0 {
		return first
	}
	return second
}
