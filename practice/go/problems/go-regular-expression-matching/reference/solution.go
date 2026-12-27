package exercise

func isMatch(s string, p string) bool {
	matches := make([][]bool, len(s)+1)
	for row := range matches {
		matches[row] = make([]bool, len(p)+1)
	}
	matches[0][0] = true
	for column := 2; column < len(p)+1; column++ {
		if p[column-1] == '*' {
			matches[0][column] = matches[0][column-2]
		}
	}
	for row := 1; row < len(s)+1; row++ {
		current := s[row-1]
		for column := 1; column < len(p)+1; column++ {
			token := p[column-1]
			if token == '*' && column >= 2 {
				previous := p[column-2]
				matches[row][column] = matches[row][column-2] || (previous == '.' || previous == current) && matches[row-1][column]
			} else if token == '.' || token == current {
				matches[row][column] = matches[row-1][column-1]
			}
		}
	}
	return matches[len(s)][len(p)]
}
