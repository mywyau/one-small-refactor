package exercise

func rangeBitwiseAnd(left int, right int) int {
	low := left
	high := right
	var shifted int = 0
	for low != high {
		low = low >> 1
		high = high >> 1
		shifted += 1
	}
	return low << shifted
}
