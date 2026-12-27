package exercise

func dailyTemperatures(temperatures []int) []int {
	days := len(temperatures)
	waits := make([]int, days)
	stack := make([]int, days)
	var size int = 0
	for day := 0; day < days; day++ {
		for size > 0 && temperatures[stack[size-1]] < temperatures[day] {
			size -= 1
			earlier := stack[size]
			waits[earlier] = day - earlier
		}
		stack[size] = day
		size += 1
	}
	return waits
}
