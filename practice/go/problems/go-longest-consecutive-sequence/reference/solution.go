package exercise

import "math"

func longestConsecutive(nums []int) int {
	values := make(map[int]bool)
	for _, value := range nums {
		values[value] = true
	}

	longest := 0
	for start := range values {
		if start != math.MinInt && values[start-1] {
			continue
		}
		end := start
		for end != math.MaxInt && values[end+1] {
			end++
		}
		longest = max(longest, end-start+1)
	}
	return longest
}
