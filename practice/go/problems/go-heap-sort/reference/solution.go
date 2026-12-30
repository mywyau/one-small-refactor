package exercise

func heapSort(nums []int) {
	for root := len(nums)/2 - 1; root >= 0; root-- {
		siftDown(nums, root, len(nums))
	}
	for end := len(nums) - 1; end > 0; end-- {
		nums[0], nums[end] = nums[end], nums[0]
		siftDown(nums, 0, end)
	}
}

func siftDown(nums []int, root, size int) {
	for root < size/2 {
		child := root*2 + 1
		if child+1 < size && nums[child+1] > nums[child] {
			child++
		}
		if nums[root] >= nums[child] {
			return
		}
		nums[root], nums[child] = nums[child], nums[root]
		root = child
	}
}
