package exercise

import (
	"slices"
	"sort"
)

func canAttendMeetings(intervals [][]int) bool {
	ordered := slices.Clone(intervals)
	sort.Slice(ordered, func(i, j int) bool { return ordered[i][0] < ordered[j][0] })
	for index := 1; index < len(ordered); index++ {
		if ordered[index][0] < ordered[index-1][1] {
			return false
		}
	}
	return true
}
