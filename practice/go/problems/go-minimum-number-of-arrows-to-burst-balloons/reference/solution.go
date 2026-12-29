package exercise

import (
	"slices"
	"sort"
)

func findMinArrowShots(points [][]int) int {
	if len(points) == 0 {
		return 0
	}
	intervals := slices.Clone(points)
	sort.Slice(intervals, func(i, j int) bool { return intervals[i][1] < intervals[j][1] })
	var arrows int = 1
	position := intervals[0][1]
	for index := 1; index < len(intervals); index++ {
		if intervals[index][0] > position {
			position = intervals[index][1]
			arrows += 1
		}
	}
	return arrows
}
