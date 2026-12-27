package exercise

func reverseBits(n uint32) uint32 {
	bits := n
	var reversed uint32 = 0
	for index := 0; index < 32; index++ {
		reversed = reversed<<1 | bits&1
		bits = (bits >> 1)
	}
	return reversed
}
