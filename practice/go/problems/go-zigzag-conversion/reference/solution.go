package exercise

func convert(s string, numRows int) string {
	if numRows == 1 || numRows >= len(s) {
		return s
	}
	output := make([]byte, len(s))
	var written int = 0
	period := 2 * (numRows - 1)
	for row := 0; row < numRows; row++ {
		index := row
		for index < len(s) {
			output[written] = s[index]
			written += 1
			diagonal := index + period - 2*row
			if row > 0 && row < numRows-1 && diagonal < len(s) {
				output[written] = s[diagonal]
				written += 1
			}
			index += period
		}
	}
	return string(output[0:])
}
