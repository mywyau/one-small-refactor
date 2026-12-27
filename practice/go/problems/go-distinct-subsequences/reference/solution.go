package exercise

func numDistinct(s string, t string) int {
	ways := make([]int, len(t)+1)
	ways[0] = 1
	for source := 0; source < len(s); source++ {
		for chosen := len(t); chosen > 0; chosen-- {
			if s[source] == t[chosen-1] {
				ways[chosen] += ways[chosen-1]
			}
		}
	}
	return ways[len(t)]
}
