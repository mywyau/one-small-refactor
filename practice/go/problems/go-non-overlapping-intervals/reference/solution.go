package exercise

import (
	"slices"
	"sort"
)

func eraseOverlapIntervals(intervals [][]int) int {
	if len(intervals) == 0 {
		return 0
	}
	ordered := slices.Clone(intervals)
	sort.Slice(ordered, func(i, j int) bool { return ordered[i][1] < ordered[j][1] })
	end := ordered[0][1]
	var removed int = 0
	for index := 1; index < len(ordered); index++ {
		if ordered[index][0] < end {
			removed += 1
		} else {
			end = ordered[index][1]
		}
	}
	return removed
}
