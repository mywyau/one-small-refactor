package exercise

import (
	"slices"
	"sort"
)

func minimumCableCost(stationCount int, cables [][]int) int {
	if stationCount <= 1 {
		return 0
	}
	ordered := slices.Clone(cables)
	sort.Slice(ordered, func(i, j int) bool { return ordered[i][2] < ordered[j][2] })
	parents := make([]int, stationCount)
	sizes := make([]int, stationCount)
	for station := 0; station < stationCount; station++ {
		parents[station] = station
		sizes[station] = 1
	}
	var connected int = 0
	var total int = 0
	for _, cable := range ordered {
		left := find(parents, cable[0])
		right := find(parents, cable[1])
		if left != right {
			total += cable[2]
			connected += 1
			if connected == stationCount-1 {
				return total
			}
			if sizes[left] < sizes[right] {
				parents[left] = right
				sizes[right] += sizes[left]
			} else {
				parents[right] = left
				sizes[left] += sizes[right]
			}
		}
	}
	return -1
}

func find(parents []int, station int) int {
	root := station
	for parents[root] != root {
		parents[root] = parents[parents[root]]
		root = parents[root]
	}
	return root
}
