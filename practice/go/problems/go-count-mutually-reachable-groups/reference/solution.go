package exercise

func countMutualGroups(locations int, roads [][]int) int {
	outgoing := edges(locations, roads, 0, 1)
	incoming := edges(locations, roads, 1, 0)
	done := make([]bool, locations)
	order := make([]int, locations)
	count := make([]int, 1)
	for location := 0; location < locations; location++ {
		finish(location, outgoing, done, order, count)
	}
	visited := make([]bool, locations)
	var groups int = 0
	for index := locations - 1; index > -1; index-- {
		entry := order[index]
		if !visited[entry] {
			groups += 1
			visit(entry, incoming, visited)
		}
	}
	return groups
}

func edges(locations int, roads [][]int, origin int, destination int) [][]int {
	counts := make([]int, locations)
	for _, road := range roads {
		counts[road[origin]] += 1
	}
	adjacent := make([][]int, locations)
	for row := range adjacent {
		adjacent[row] = make([]int, 0)
	}
	for location := 0; location < locations; location++ {
		adjacent[location] = make([]int, counts[location])
		counts[location] = 0
	}
	for _, road := range roads {
		location := road[origin]
		adjacent[location][counts[location]] = road[destination]
		counts[location] += 1
	}
	return adjacent
}

func finish(location int, adjacent [][]int, seen []bool, order []int, count []int) {
	if seen[location] {
		return
	}
	seen[location] = true
	for _, neighbour := range adjacent[location] {
		finish(neighbour, adjacent, seen, order, count)
	}
	order[count[0]] = location
	count[0] += 1
}

func visit(location int, adjacent [][]int, seen []bool) {
	if seen[location] {
		return
	}
	seen[location] = true
	for _, neighbour := range adjacent[location] {
		visit(neighbour, adjacent, seen)
	}
}
