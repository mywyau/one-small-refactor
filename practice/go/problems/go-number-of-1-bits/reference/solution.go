package exercise

func hammingWeight(n uint32) int {
	bits := n
	var count int = 0
	for bits != 0 {
		bits &= bits - 1
		count += 1
	}
	return count
}
