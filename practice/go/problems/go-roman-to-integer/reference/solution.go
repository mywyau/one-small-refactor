package exercise

func romanToInt(s string) int {
	var total int = 0
	var nextValue int = 0
	for index := len(s) - 1; index > -1; index-- {
		value := romanValue(s[index])
		if value < nextValue {
			total -= value
		} else {
			total += value
		}
		nextValue = value
	}
	return total
}

func romanValue(symbol byte) int {
	if symbol == 'I' {
		return 1
	}
	if symbol == 'V' {
		return 5
	}
	if symbol == 'X' {
		return 10
	}
	if symbol == 'L' {
		return 50
	}
	if symbol == 'C' {
		return 100
	}
	if symbol == 'D' {
		return 500
	}
	return 1000
}
