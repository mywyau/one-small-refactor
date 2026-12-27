package exercise

func isInterleave(s1 string, s2 string, s3 string) bool {
	if len(s1)+len(s2) != len(s3) {
		return false
	}
	possible := make([]bool, len(s2)+1)
	possible[0] = true
	for i := 1; i < len(s2)+1; i++ {
		possible[i] = possible[i-1] && s2[i-1] == s3[i-1]
	}
	for first := 1; first < len(s1)+1; first++ {
		possible[0] = possible[0] && s1[first-1] == s3[first-1]
		for second := 1; second < len(s2)+1; second++ {
			desired := s3[first+second-1]
			possible[second] = possible[second] && s1[first-1] == desired || possible[second-1] && s2[second-1] == desired
		}
	}
	return possible[len(s2)]
}
