package exercise

import "slices"

func combinationSum(candidates []int, target int) [][]int {
	return search(candidates, 0, target, []int{}, [][]int{})
}

func search(candidates []int, first int, remaining int, pathInput []int, resultInput [][]int) [][]int {
	path := pathInput
	result := resultInput
	if remaining == 0 {
		result = append(result, slices.Clone(path))
		return result
	}
	for index := first; index < len(candidates); index++ {
		value := candidates[index]
		if value <= remaining {
			path = append(path, value)
			result = search(candidates, index, remaining-value, path, result)
			path = path[:len(path)-1]
		}
	}
	return result
}
