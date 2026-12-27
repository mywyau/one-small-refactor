package exercise

import "slices"

func subsetsWithDup(nums []int) [][]int {
	sortedValues := slices.Clone(nums)
	slices.Sort(sortedValues)
	return search(sortedValues, 0, []int{}, [][]int{})
}

func search(nums []int, first int, pathInput []int, resultInput [][]int) [][]int {
	path := pathInput
	result := resultInput
	result = append(result, slices.Clone(path))
	for index := first; index < len(nums); index++ {
		if index == first || nums[index] != nums[index-1] {
			path = append(path, nums[index])
			result = search(nums, index+1, path, result)
			path = path[:len(path)-1]
		}
	}
	return result
}
