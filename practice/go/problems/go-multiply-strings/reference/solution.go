package exercise

func multiply(num1 string, num2 string) string {
	digits := make([]int, len(num1)+len(num2))
	zero := int('0')
	for i := len(num1) - 1; i > -1; i-- {
		for j := len(num2) - 1; j > -1; j-- {
			product := (int(num1[i]) - zero) * (int(num2[j]) - zero)
			index := i + j + 1
			total := digits[index] + product
			digits[index] = total % 10
			digits[index-1] += total / 10
		}
	}
	var start int = 0
	for start+1 < len(digits) && digits[start] == 0 {
		start += 1
	}
	output := make([]byte, len(digits)-start)
	for i := start; i < len(digits); i++ {
		output[i-start] = byte((digits[i] + zero))
	}
	return string(output[0:])
}
