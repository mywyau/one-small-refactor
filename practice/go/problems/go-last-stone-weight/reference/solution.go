package exercise

func lastStoneWeight(stones []int) int {
	heap := make([][]int, len(stones))
	for row := range heap {
		heap[row] = make([]int, 0)
	}
	var size int = 0
	for _, stone := range stones {
		heapPush(heap, size, []int{-stone})
		size += 1
	}
	for size > 1 {
		largest := -heapPop(heap, size)[0]
		size -= 1
		next := -heapPop(heap, size)[0]
		size -= 1
		if largest > next {
			heapPush(heap, size, []int{next - largest})
			size += 1
		}
	}
	if size == 0 {
		return 0
	}
	return -heap[0][0]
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
