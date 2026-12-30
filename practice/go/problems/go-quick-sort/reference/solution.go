package exercise

func quickSort(nums []int) {
	sortRange(nums, 0, len(nums)-1)
}

func sortRange(nums []int, low, high int) {
	for low < high {
		pivot := nums[low+(high-low)/2]
		less, index, greater := low, low, high

		for index <= greater {
			if nums[index] < pivot {
				nums[less], nums[index] = nums[index], nums[less]
				less++
				index++
			} else if nums[index] > pivot {
				nums[index], nums[greater] = nums[greater], nums[index]
				greater--
			} else {
				index++
			}
		}

		// Recurse into the smaller side to keep the call stack shallow.
		if less-low < high-greater {
			sortRange(nums, low, less-1)
			low = greater + 1
		} else {
			sortRange(nums, greater+1, high)
			high = less - 1
		}
	}
}
