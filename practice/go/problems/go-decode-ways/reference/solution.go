package exercise

func numDecodings(s string) int {
	if len(s) == 0 {
		return 0
	}
	var suffix int = 1
	var nextSuffix int = 0
	for index := len(s) - 1; index > -1; index-- {
		var ways int = 0
		if s[index] != '0' {
			ways = suffix
			if index+1 < len(s) {
				second := s[index+1]
				if s[index] == '1' || s[index] == '2' && second <= '6' {
					ways += nextSuffix
				}
			}
		}
		nextSuffix = suffix
		suffix = ways
	}
	return suffix
}
