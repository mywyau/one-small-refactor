package exercise

import "strconv"

func evalRpn(tokens []string) int {
	stack := make([]int, len(tokens))
	var size int = 0
	for _, token := range tokens {
		if token == "+" || token == "-" || token == "*" || token == "/" {
			right := stack[size-1]
			left := stack[size-2]
			size -= 1
			if token == "+" {
				stack[size-1] = left + right
			} else if token == "-" {
				stack[size-1] = left - right
			} else if token == "*" {
				stack[size-1] = left * right
			} else {
				stack[size-1] = left / right
			}
		} else {
			number, _ := strconv.Atoi(token)
			stack[size] = number
			size += 1
		}
	}
	return stack[0]
}
