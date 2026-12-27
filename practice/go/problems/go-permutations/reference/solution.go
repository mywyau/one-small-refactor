package exercise

import "slices"

func permute(nums []int) [][]int {
	used := make([]bool, len(nums))
	return search(nums, used, []int{}, [][]int{})
}

func search(nums []int, used []bool, pathInput []int, resultInput [][]int) [][]int {
	path := pathInput
	result := resultInput
	if len(path) == len(nums) {
		result = append(result, slices.Clone(path))
		return result
	}
	for index := 0; index < len(nums); index++ {
		if !used[index] {
			used[index] = true
			path = append(path, nums[index])
			result = search(nums, used, path, result)
			path = path[:len(path)-1]
			used[index] = false
		}
	}
	return result
}
