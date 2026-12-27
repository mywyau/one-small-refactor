package exercise

func maximumCoverageScore(scores []int, links [][]int) int {
	if len(scores) == 0 {
		return 0
	}
	degrees := make([]int, len(scores))
	for _, link := range links {
		degrees[link[0]] += 1
		degrees[link[1]] += 1
	}
	neighbours := make([][]int, len(scores))
	for row := range neighbours {
		neighbours[row] = make([]int, 0)
	}
	for building := 0; building < len(scores); building++ {
		neighbours[building] = make([]int, degrees[building])
		degrees[building] = 0
	}
	for _, link := range links {
		left := link[0]
		right := link[1]
		neighbours[left][degrees[left]] = right
		neighbours[right][degrees[right]] = left
		degrees[left] += 1
		degrees[right] += 1
	}
	use := make([]int, len(scores))
	skip := make([]int, len(scores))
	visit(0, -1, scores, neighbours, use, skip)
	return max(use[0], skip[0])
}

func visit(building int, parent int, scores []int, neighbours [][]int, use []int, skip []int) {
	use[building] = scores[building]
	for _, child := range neighbours[building] {
		if child != parent {
			visit(child, building, scores, neighbours, use, skip)
			use[building] += skip[child]
			skip[building] += max(use[child], skip[child])
		}
	}
}
