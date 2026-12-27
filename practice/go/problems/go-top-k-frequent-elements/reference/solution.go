package exercise

func topKFrequent(nums []int, k int) []int {
	frequencies := make(map[int]int)
	for _, value := range nums {
		frequencies[value]++
	}

	buckets := make([][]int, len(nums)+1)
	for value, count := range frequencies {
		buckets[count] = append(buckets[count], value)
	}

	result := make([]int, 0, k)
	for count := len(nums); count > 0 && len(result) < k; count-- {
		for _, value := range buckets[count] {
			result = append(result, value)
			if len(result) == k {
				break
			}
		}
	}
	return result
}
