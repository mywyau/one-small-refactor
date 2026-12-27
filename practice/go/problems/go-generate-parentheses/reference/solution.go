package exercise

func generateParenthesis(n int) []string {
	return build("", n, n, []string{})
}

func build(prefixValue string, opens int, closes int, resultInput []string) []string {
	result := resultInput
	if opens == 0 && closes == 0 {
		result = append(result, prefixValue)
		return result
	}
	if opens > 0 {
		result = build(prefixValue+"(", opens-1, closes, result)
	}
	if closes > opens {
		result = build(prefixValue+")", opens, closes-1, result)
	}
	return result
}
