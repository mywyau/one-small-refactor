package exercise

func kClosest(points [][]int, k int) [][]int {
	if k == 0 {
		return [][]int{}
	}
	heap := make([][]int64, k)
	for row := range heap {
		heap[row] = make([]int64, 0)
	}
	var size int = 0
	for index := 0; index < len(points); index++ {
		x := int64(points[index][0])
		y := int64(points[index][1])
		distance := x*x + y*y
		if size < k {
			heapPush(heap, size, []int64{-distance, int64(index)})
			size += 1
		} else if -distance > heap[0][0] {
			heapPop(heap, size)
			heapPush(heap, size-1, []int64{-distance, int64(index)})
		}
	}
	nearest := make([][]int, k)
	for row := range nearest {
		nearest[row] = make([]int, 0)
	}
	for index := 0; index < k; index++ {
		nearest[index] = points[int(heap[index][1])]
	}
	return nearest
}

func heapPush(heap [][]int64, size int, entry []int64) {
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

func heapPop(heap [][]int64, size int) []int64 {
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
