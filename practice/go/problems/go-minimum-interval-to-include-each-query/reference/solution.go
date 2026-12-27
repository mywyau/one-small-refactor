package exercise

import (
	"slices"
	"sort"
)

func minInterval(intervals [][]int, queries []int) []int {
	ordered := slices.Clone(intervals)
	sort.Slice(ordered, func(i, j int) bool { return ordered[i][0] < ordered[j][0] })
	indexed := make([][]int, len(queries))
	for row := range indexed {
		indexed[row] = make([]int, 2)
	}
	for index := 0; index < len(queries); index++ {
		indexed[index][0] = queries[index]
		indexed[index][1] = index
	}
	sort.Slice(indexed, func(i, j int) bool { return indexed[i][0] < indexed[j][0] })
	answers := make([]int, len(queries))
	heap := make([][]int, len(ordered))
	for row := range heap {
		heap[row] = make([]int, 0)
	}
	var size int = 0
	var current int = 0
	for _, query := range indexed {
		value := query[0]
		for current < len(ordered) && ordered[current][0] <= value {
			end := ordered[current][1]
			length := end - ordered[current][0] + 1
			heapPush(heap, size, []int{length, end})
			size += 1
			current += 1
		}
		for size > 0 && heap[0][1] < value {
			heapPop(heap, size)
			size -= 1
		}
		if size == 0 {
			answers[query[1]] = -1
		} else {
			answers[query[1]] = heap[0][0]
		}
	}
	return answers
}

func heapPush(heap [][]int, size int, entry []int) {
	index := size
	for index > 0 {
		parent := (index - 1) / 2
		if heap[parent][0] <= entry[0] {
			heap[index] = entry
			return
		}
		heap[index] = heap[parent]
		index = parent
	}
	heap[0] = entry
}

func heapPop(heap [][]int, size int) []int {
	smallest := heap[0]
	last := heap[size-1]
	remaining := size - 1
	var index int = 0
	var child int = 1
	for child < remaining {
		if child+1 < remaining && heap[child+1][0] < heap[child][0] {
			child += 1
		}
		if last[0] <= heap[child][0] {
			heap[index] = last
			return smallest
		}
		heap[index] = heap[child]
		index = child
		child = 2*index + 1
	}
	heap[index] = last
	return smallest
}
