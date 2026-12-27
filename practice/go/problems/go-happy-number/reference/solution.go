package exercise

func isHappy(n int) bool {
	slow := n
	fast := digitSquareSum(n)
	for slow != fast {
		slow = digitSquareSum(slow)
		fast = digitSquareSum(digitSquareSum(fast))
	}
	return slow == 1
}

func digitSquareSum(n int) int {
	remaining := n
	var total int = 0
	for remaining > 0 {
		digit := remaining % 10
		total += digit * digit
		remaining = remaining / 10
	}
	return total
}
