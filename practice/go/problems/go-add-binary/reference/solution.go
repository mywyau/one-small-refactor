package exercise

func addBinary(a string, b string) string {
	result := make([]byte, max(len(a), len(b))+1)
	write := len(result)
	i := len(a) - 1
	j := len(b) - 1
	var carry int = 0
	for i >= 0 || j >= 0 || carry > 0 {
		total := carry
		if i >= 0 {
			total += int(a[i]) - int('0')
			i -= 1
		}
		if j >= 0 {
			total += int(b[j]) - int('0')
			j -= 1
		}
		write -= 1
		result[write] = byte((int('0') + total%2))
		carry = total / 2
	}
	return string(result[write:])
}
