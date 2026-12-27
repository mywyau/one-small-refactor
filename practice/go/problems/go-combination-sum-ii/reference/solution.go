package exercise

import "slices"

func combinationSum2(candidates []int, target int) [][]int {
	sortedValues := slices.Clone(candidates)
	slices.Sort(sortedValues)
	return search(sortedValues, 0, target, []int{}, [][]int{})
}

func search(values []int, first int, remaining int, pathInput []int, resultInput [][]int) [][]int {
	path := pathInput
	result := resultInput
	if remaining == 0 {
		result = append(result, slices.Clone(path))
		return result
	}
	index := first
	for index < len(values) && values[index] <= remaining {
		if index == first || values[index] != values[index-1] {
			path = append(path, values[index])
			result = search(values, index+1, remaining-values[index], path, result)
			path = path[:len(path)-1]
		}
		index += 1
	}
	return result
}
