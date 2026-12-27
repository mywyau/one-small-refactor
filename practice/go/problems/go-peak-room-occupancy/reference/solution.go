package exercise

import "sort"

func peakOccupancy(visits [][]int) int {
	events := make([][]int, len(visits)*2)
	for row := range events {
		events[row] = make([]int, 2)
	}
	var count int = 0
	for _, visit := range visits {
		if visit[0] < visit[1] {
			events[count][0] = visit[0]
			events[count][1] = 1
			events[count+1][0] = visit[1]
			events[count+1][1] = -1
			count += 2
		}
	}
	ordered := events[:count]
	sort.Slice(ordered, func(i, j int) bool { return ordered[i][0] < ordered[j][0] })
	var current int = 0
	var peak int = 0
	var i int = 0
	for i < count {
		time := ordered[i][0]
		for i < count && ordered[i][0] == time {
			current += ordered[i][1]
			i += 1
		}
		peak = max(peak, current)
	}
	return peak
}
