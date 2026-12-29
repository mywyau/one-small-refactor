package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, true, isPalindrome(1221))
	expect(t, true, isPalindrome(12321))
	expect(t, false, isPalindrome(-121))
	expect(t, false, isPalindrome(120))
	expect(t, true, isPalindrome(0))
	expect(t, false, isPalindrome(2147483647))
}
