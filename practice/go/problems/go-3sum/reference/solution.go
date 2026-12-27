package exercise

import "slices"

func threeSum(nums []int) [][]int {
	sortedValues := slices.Clone(nums)
	slices.Sort(sortedValues)
	triplets := [][]int{}
	for index := 0; index < len(sortedValues)-2; index++ {
		first := sortedValues[index]
		if first <= 0 && (index == 0 || sortedValues[index-1] != first) {
			left := index + 1
			right := len(sortedValues) - 1
			for left < right {
				total := int64(first) + int64(sortedValues[left]) + int64(sortedValues[right])
				if total < 0 {
					left += 1
				} else if total > 0 {
					right -= 1
				} else {
					triplet := []int{}
					triplet = append(triplet, first)
					triplet = append(triplet, sortedValues[left])
					triplet = append(triplet, sortedValues[right])
					triplets = append(triplets, triplet)
					left += 1
					right -= 1
					for left < right && sortedValues[left] == sortedValues[left-1] {
						left += 1
					}
					for left < right && sortedValues[right] == sortedValues[right+1] {
						right -= 1
					}
				}
			}
		}
	}
	return triplets
}
