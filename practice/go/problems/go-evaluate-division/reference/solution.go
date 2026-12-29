package exercise

func calcEquation(equations [][]string, values []float64, queries [][]string) []float64 {
	indices := make(map[string]int)
	capacity := 2*len(equations) + 1
	edges := make([][]float64, capacity)
	for row := range edges {
		edges[row] = make([]float64, capacity)
	}
	var nextIndex int = 1
	for index := 0; index < len(equations); index++ {
		first := equations[index][0]
		second := equations[index][1]
		if indices[first] == 0 {
			indices[first] = nextIndex
			nextIndex += 1
		}
		if indices[second] == 0 {
			indices[second] = nextIndex
			nextIndex += 1
		}
		a := indices[first]
		b := indices[second]
		edges[a][b] = values[index]
		edges[b][a] = 1.0 / values[index]
	}
	result := make([]float64, len(queries))
	for index := 0; index < len(queries); index++ {
		origin := indices[queries[index][0]]
		target := indices[queries[index][1]]
		result[index] = -1.0
		if origin > 0 && target > 0 {
			visited := make([]bool, nextIndex)
			result[index] = ratio(edges, visited, origin, target)
		}
	}
	return result
}

func ratio(edges [][]float64, visited []bool, current int, target int) float64 {
	if current == target {
		return 1.0
	}
	visited[current] = true
	for neighbour := 1; neighbour < len(visited); neighbour++ {
		if !visited[neighbour] && edges[current][neighbour] > 0.0 {
			remainder := ratio(edges, visited, neighbour, target)
			if remainder > 0.0 {
				return edges[current][neighbour] * remainder
			}
		}
	}
	return -1.0
}
