package exercise

import "strconv"

func summaryRanges(nums []int) []string {
	result := []string{}
	var start int = 0
	for start < len(nums) {
		end := start
		for end+1 < len(nums) && int64(nums[end+1]) == int64(nums[end])+1 {
			end += 1
		}
		value := strconv.Itoa(nums[start])
		if end > start {
			value = value + "->" + strconv.Itoa(nums[end])
		}
		result = append(result, value)
		start = end + 1
	}
	return result
}
