package exercise

func longestPalindrome(s string) string {
	var bestStart int = 0
	var bestLength int = 0
	for center := 0; center < len(s); center++ {
		odd := palindromeLength(s, center, center)
		even := palindromeLength(s, center, center+1)
		length := max(odd, even)
		if length > bestLength {
			bestStart = center - (length-1)/2
			bestLength = length
		}
	}
	return s[bestStart : bestStart+bestLength]
}

func palindromeLength(s string, first int, last int) int {
	left := first
	right := last
	for left >= 0 && right < len(s) && s[left] == s[right] {
		left -= 1
		right += 1
	}
	return right - left - 1
}
