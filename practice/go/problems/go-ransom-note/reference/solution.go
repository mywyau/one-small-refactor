package exercise

func canConstruct(ransomNote string, magazine string) bool {
	counts := make([]int, 26)
	a := int('a')
	for index := 0; index < len(magazine); index++ {
		counts[int(magazine[index])-a] += 1
	}
	for index := 0; index < len(ransomNote); index++ {
		letter := int(ransomNote[index]) - a
		if counts[letter] == 0 {
			return false
		}
		counts[letter] -= 1
	}
	return true
}
