package exercise

func reverse(x int) int {
	remaining := x
	var result int = 0
	for remaining != 0 {
		digit := remaining % 10
		remaining = remaining / 10
		if result > 214748364 || result == 214748364 && digit > 7 {
			return 0
		}
		if result < -214748364 || result == -214748364 && digit < -8 {
			return 0
		}
		result = result*10 + digit
	}
	return result
}
