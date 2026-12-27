package exercise

import "slices"

func findCheapestPrice(n int, flights [][]int, src int, dst int, k int) int {
	costs := make([]int, n)
	for airport := 0; airport < n; airport++ {
		costs[airport] = -1
	}
	costs[src] = 0
	for step := 0; step < k+1; step++ {
		next := slices.Clone(costs)
		for _, flight := range flights {
			origin := flight[0]
			destination := flight[1]
			if costs[origin] >= 0 {
				candidate := costs[origin] + flight[2]
				if next[destination] == -1 || candidate < next[destination] {
					next[destination] = candidate
				}
			}
		}
		costs = next
	}
	return costs[dst]
}
