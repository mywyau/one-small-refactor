package exercise

func networkDelayTime(times [][]int, n int, k int) int {
	distances := shortestPaths(n+1, times, k)
	var delay int64 = 0
	for nodeIndex := 1; nodeIndex < n+1; nodeIndex++ {
		if distances[nodeIndex] < 0 {
			return -1
		}
		delay = max(delay, distances[nodeIndex])
	}
	return int(delay)
}

func shortestPaths(locations int, roads [][]int, start int) []int64 {
	distances := make([]int64, locations)
	firstEdge := make([]int, locations)
	nextEdge := make([]int, len(roads))
	for location := 0; location < locations; location++ {
		distances[location] = -1
		firstEdge[location] = -1
	}
	for edge := 0; edge < len(roads); edge++ {
		origin := roads[edge][0]
		nextEdge[edge] = firstEdge[origin]
		firstEdge[origin] = edge
	}
	distances[start] = 0
	frontier := make([][]int64, len(roads)+1)
	for row := range frontier {
		frontier[row] = make([]int64, 0)
	}
	heapPush(frontier, 0, []int64{0, int64(start)})
	var size int = 1
	for size > 0 {
		entry := heapPop(frontier, size)
		size -= 1
		distance := entry[0]
		location := int(entry[1])
		if distance == distances[location] {
			edge := firstEdge[location]
			for edge != -1 {
				destination := roads[edge][1]
				candidate := distance + int64(roads[edge][2])
				if distances[destination] < 0 || candidate < distances[destination] {
					distances[destination] = candidate
					heapPush(frontier, size, []int64{candidate, int64(destination)})
					size += 1
				}
				edge = nextEdge[edge]
			}
		}
	}
	return distances
}

func heapPush(heap [][]int64, size int, entry []int64) {
	index := size
	for index > 0 {
		parent := (index - 1) / 2
		if heap[parent][0] <= entry[0] {
			heap[index] = entry
			return
		}
		heap[index] = heap[parent]
		index = parent
	}
	heap[0] = entry
}

func heapPop(heap [][]int64, size int) []int64 {
	smallest := heap[0]
	last := heap[size-1]
	remaining := size - 1
	var index int = 0
	var child int = 1
	for child < remaining {
		if child+1 < remaining && heap[child+1][0] < heap[child][0] {
			child += 1
		}
		if last[0] <= heap[child][0] {
			heap[index] = last
			return smallest
		}
		heap[index] = heap[child]
		index = child
		child = 2*index + 1
	}
	heap[index] = last
	return smallest
}
