package exercise

func letterCombinations(digits string) []string {
	result := []string{}
	if len(digits) == 0 {
		return result
	}
	letters := []string{"abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"}
	return expand(digits, letters, 0, "", result)
}

func expand(digits string, letters []string, index int, prefixValue string, resultInput []string) []string {
	result := resultInput
	if index == len(digits) {
		result = append(result, prefixValue)
		return result
	}
	choices := letters[int(digits[index])-int('2')]
	for choice := 0; choice < len(choices); choice++ {
		result = expand(digits, letters, index+1, prefixValue+choices[choice:choice+1], result)
	}
	return result
}
