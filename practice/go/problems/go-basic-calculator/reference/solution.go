package exercise

func calculate(s string) int {
	totals := make([]int, len(s))
	signs := make([]int, len(s))
	var depth int = 0
	var total int = 0
	var sign int = 1
	var index int = 0
	for index < len(s) {
		token := s[index]
		if token >= '0' && token <= '9' {
			var number int = 0
			for index < len(s) && (s[index] >= '0' && s[index] <= '9') {
				number = number*10 + int(s[index]) - int('0')
				index += 1
			}
			total += sign * number
		} else {
			if token == '+' {
				sign = 1
			} else if token == '-' {
				sign = -1
			} else if token == '(' {
				totals[depth] = total
				signs[depth] = sign
				depth += 1
				total = 0
				sign = 1
			} else if token == ')' {
				depth -= 1
				total = totals[depth] + signs[depth]*total
			}
			index += 1
		}
	}
	return total
}
