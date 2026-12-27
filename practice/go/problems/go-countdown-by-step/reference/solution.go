package exercise

func countdown(start, step int) []int {
	values := make([]int, 0, start/step+1)
	current := start
	for current >= 0 {
		values = append(values, current)
		current -= step
	}
	return values
}
