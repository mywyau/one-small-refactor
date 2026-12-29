package exercise

func isPalindrome(x int) bool {
	if x < 0 || x != 0 && x%10 == 0 {
		return false
	}
	remaining := x
	var reversedHalf int = 0
	for remaining > reversedHalf {
		reversedHalf = reversedHalf*10 + remaining%10
		remaining = remaining / 10
	}
	return remaining == reversedHalf || remaining == reversedHalf/10
}
