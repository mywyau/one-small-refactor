package exercise

import "slices"

func combine(n int, k int) [][]int {
	return collect(n, k, 1, []int{}, [][]int{})
}

func collect(n int, remaining int, start int, path []int, result [][]int) [][]int {
	output := result
	current := path
	if remaining == 0 {
		output = append(output, slices.Clone(current))
		return output
	}
	for value := start; value < n-remaining+2; value++ {
		current = append(current, value)
		output = collect(n, remaining-1, value+1, current, output)
		current = current[:len(current)-1]
	}
	return output
}
