package exercise

import "slices"

func minMeetingRooms(intervals [][]int) int {
	starts := make([]int, len(intervals))
	ends := make([]int, len(intervals))
	var count int = 0
	for _, interval := range intervals {
		if interval[0] < interval[1] {
			starts[count] = interval[0]
			ends[count] = interval[1]
			count += 1
		}
	}
	sortedStarts := starts[:count]
	sortedEnds := ends[:count]
	slices.Sort(sortedStarts)
	slices.Sort(sortedEnds)
	var peak int = 0
	var active int = 0
	var ending int = 0
	for _, start := range sortedStarts {
		for ending < count && sortedEnds[ending] <= start {
			active -= 1
			ending += 1
		}
		active += 1
		peak = max(peak, active)
	}
	return peak
}
