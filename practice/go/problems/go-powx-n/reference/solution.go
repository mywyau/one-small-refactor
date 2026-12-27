package exercise

func myPow(x float64, n int) float64 {
	factor := x
	exponent := int64(n)
	if exponent < 0 {
		factor = 1.0 / factor
		exponent = -exponent
	}
	var result float64 = 1.0
	for exponent > 0 {
		if exponent%2 == 1 {
			result *= factor
		}
		exponent = exponent / 2
		factor *= factor
	}
	return result
}
