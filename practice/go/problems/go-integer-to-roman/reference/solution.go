package exercise

func intToRoman(num int) string {
	values := []int{1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1}
	symbols := []string{"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"}
	remaining := num
	var result string = ""
	for index := 0; index < len(values); index++ {
		for remaining >= values[index] {
			result = result + symbols[index]
			remaining -= values[index]
		}
	}
	return result
}
