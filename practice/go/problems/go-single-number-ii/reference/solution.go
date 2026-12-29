package exercise

func singleNumber(nums []int) int {
	var once int = 0
	var twice int = 0
	for _, value := range nums {
		once = (once ^ value) & ^twice
		twice = (twice ^ value) & ^once
	}
	return once
}
