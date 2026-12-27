package exercise

import "slices"

func kthFastest(times []int, k int) int {
	values := slices.Clone(times)
	slices.Sort(values)
	return values[k-1]
}
