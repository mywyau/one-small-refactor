package exercise

func minimumAssignmentCost(costs [][]int) int {
	size := len(costs)
	count := 1 << size
	minimum := make([]int, count)
	for mask := 1; mask < count; mask++ {
		minimum[mask] = 2147483647
	}
	for mask := 0; mask < count-1; mask++ {
		var worker int = 0
		bits := mask
		for bits > 0 {
			bits &= bits - 1
			worker += 1
		}
		for shift := 0; shift < size; shift++ {
			bit := 1 << shift
			if mask&bit == 0 {
				next := mask | bit
				minimum[next] = min(minimum[next], minimum[mask]+costs[worker][shift])
			}
		}
	}
	return minimum[count-1]
}
