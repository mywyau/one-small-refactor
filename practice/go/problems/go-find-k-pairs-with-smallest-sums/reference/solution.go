package exercise

func kSmallestPairs(nums1 []int, nums2 []int, k int) [][]int {
	result := [][]int{}
	if len(nums2) == 0 || k == 0 {
		return result
	}
	rows := min(k, len(nums1))
	heap := make([][]int64, rows)
	for row := range heap {
		heap[row] = make([]int64, 0)
	}
	var size int = 0
	for index := 0; index < rows; index++ {
		sumValue := int64(nums1[index]) + int64(nums2[0])
		heapPush(heap, size, []int64{sumValue, int64(index), 0})
		size += 1
	}
	for size > 0 && len(result) < k {
		entry := heapPop(heap, size)
		size -= 1
		row := int(entry[1])
		col := int(entry[2])
		result = append(result, []int{nums1[row], nums2[col]})
		if col+1 < len(nums2) {
			sumValue := int64(nums1[row]) + int64(nums2[col+1])
			heapPush(heap, size, []int64{sumValue, int64(row), int64((col + 1))})
			size += 1
		}
	}
	return result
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
