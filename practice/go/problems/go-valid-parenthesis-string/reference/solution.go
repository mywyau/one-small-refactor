package exercise

func checkValidString(s string) bool {
	var minimum int = 0
	var maximum int = 0
	for i := 0; i < len(s); i++ {
		token := s[i]
		if token == '(' {
			minimum += 1
			maximum += 1
		} else if token == ')' {
			minimum -= 1
			maximum -= 1
		} else {
			minimum -= 1
			maximum += 1
		}
		if maximum < 0 {
			return false
		}
		minimum = max(0, minimum)
	}
	return minimum == 0
}
