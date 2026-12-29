package exercise

import (
	"math"
	"strconv"
)

func maxPoints(points [][]int) int {
	var best int = 0
	for anchor := 0; anchor < len(points); anchor++ {
		slopes := make(map[string]int)
		best = max(best, 1)
		for index := anchor + 1; index < len(points); index++ {
			dx := points[index][0] - points[anchor][0]
			dy := points[index][1] - points[anchor][1]
			divisor := gcd(int(math.Abs(float64(dx))), int(math.Abs(float64(dy))))
			dx = dx / divisor
			dy = dy / divisor
			if dx < 0 || dx == 0 && dy < 0 {
				dx = -dx
				dy = -dy
			}
			key := strconv.Itoa(dx) + ":" + strconv.Itoa(dy)
			count := slopes[key] + 1
			slopes[key] = count
			best = max(best, count+1)
		}
	}
	return best
}

func gcd(a int, b int) int {
	first := a
	second := b
	for second != 0 {
		remainder := first % second
		first = second
		second = remainder
	}
	return first
}
