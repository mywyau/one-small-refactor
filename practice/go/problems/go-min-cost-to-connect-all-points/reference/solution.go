package exercise

import "math"

func minCostConnectPoints(points [][]int) int {
	if len(points) == 0 {
		return 0
	}
	added := make([]bool, len(points))
	cheapest := make([]int, len(points))
	for index := 1; index < len(points); index++ {
		cheapest[index] = 2147483647
	}
	var total int = 0
	for step := 0; step < len(points); step++ {
		nearest := -1
		for index := 0; index < len(points); index++ {
			if !added[index] && (nearest < 0 || cheapest[index] < cheapest[nearest]) {
				nearest = index
			}
		}
		added[nearest] = true
		total += cheapest[nearest]
		for index := 0; index < len(points); index++ {
			if !added[index] {
				distance := int(math.Abs(float64(points[nearest][0]-points[index][0]))) + int(math.Abs(float64(points[nearest][1]-points[index][1])))
				cheapest[index] = min(cheapest[index], distance)
			}
		}
	}
	return total
}
