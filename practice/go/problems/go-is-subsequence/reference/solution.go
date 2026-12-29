package exercise

func isSubsequence(s string, t string) bool {
	var matched int = 0
	for index := 0; index < len(t); index++ {
		if matched < len(s) && s[matched] == t[index] {
			matched += 1
		}
	}
	return matched == len(s)
}
