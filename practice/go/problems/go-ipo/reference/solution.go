package exercise

import "sort"

func findMaximizedCapital(k int, w int, profits []int, capital []int) int {
	projects := make([][]int, len(profits))
	for row := range projects {
		projects[row] = make([]int, 2)
	}
	for index := 0; index < len(profits); index++ {
		projects[index][0] = capital[index]
		projects[index][1] = profits[index]
	}
	sort.Slice(projects, func(i, j int) bool { return projects[i][0] < projects[j][0] })
	available := make([][]int, len(profits))
	for row := range available {
		available[row] = make([]int, 0)
	}
	var size int = 0
	var next int = 0
	balance := w
	for step := 0; step < k; step++ {
		for next < len(projects) && projects[next][0] <= balance {
			heapPush(available, size, []int{-projects[next][1]})
			size += 1
			next += 1
		}
		if size == 0 {
			return balance
		}
		choice := heapPop(available, size)
		balance -= choice[0]
		size -= 1
	}
	return balance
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
