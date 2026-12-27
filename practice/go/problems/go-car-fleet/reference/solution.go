package exercise

import "sort"

func carFleet(target int, position []int, speed []int) int {
	cars := make([][]int, len(position))
	for row := range cars {
		cars[row] = make([]int, 2)
	}
	for index := 0; index < len(position); index++ {
		cars[index][0] = position[index]
		cars[index][1] = speed[index]
	}
	sort.Slice(cars, func(i, j int) bool { return cars[i][0] > cars[j][0] })
	var fleets int = 0
	slowestArrival := -1.0
	for _, car := range cars {
		duration := float64((target - car[0])) / float64(car[1])
		if duration > slowestArrival {
			slowestArrival = duration
			fleets += 1
		}
	}
	return fleets
}
