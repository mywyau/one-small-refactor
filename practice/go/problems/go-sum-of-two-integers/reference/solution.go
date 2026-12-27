package exercise

func getSum(a int, b int) int {
	sumValue := a
	carry := b
	for carry != 0 {
		carryBits := sumValue & carry << 1
		sumValue ^= carry
		carry = carryBits
	}
	return int(int32(sumValue))
}
