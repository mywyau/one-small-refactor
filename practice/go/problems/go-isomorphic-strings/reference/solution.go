package exercise

func isIsomorphic(s string, t string) bool {
	if len(s) != len(t) {
		return false
	}
	left := make([]int, 128)
	right := make([]int, 128)
	for index := 0; index < len(s); index++ {
		first := int(s[index])
		second := int(t[index])
		if left[first] != right[second] {
			return false
		}
		left[first] = index + 1
		right[second] = index + 1
	}
	return true
}
