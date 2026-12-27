package exercise

import "slices"

func rangeMinimums(elevations []int, ranges [][]int) []int {
	size := len(elevations)
	if size == 0 {
		return []int{}
	}
	logs := make([]int, size+1)
	for length := 2; length < len(logs); length++ {
		logs[length] = 1 + logs[length/2]
	}
	table := make([][]int, logs[size]+1)
	for row := range table {
		table[row] = make([]int, size)
	}
	table[0] = slices.Clone(elevations)
	for level := 1; level < len(table); level++ {
		half := 1 << (level - 1)
		for index := 0; index < size-2*half+1; index++ {
			table[level][index] = min(table[level-1][index], table[level-1][index+half])
		}
	}
	result := make([]int, len(ranges))
	for index := 0; index < len(ranges); index++ {
		left := ranges[index][0]
		right := ranges[index][1]
		level := logs[right-left+1]
		result[index] = min(table[level][left], table[level][right-1<<level+1])
	}
	return result
}
