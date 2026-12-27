package exercise

func componentsAfterLinks(buildings int, links [][]int) []int {
	parents := make([]int, buildings)
	sizes := make([]int, buildings)
	for building := 0; building < buildings; building++ {
		parents[building] = building
		sizes[building] = 1
	}
	groups := buildings
	history := make([]int, len(links))
	for index := 0; index < len(links); index++ {
		left := find(parents, links[index][0])
		right := find(parents, links[index][1])
		if left != right {
			groups -= 1
			if sizes[left] < sizes[right] {
				parents[left] = right
				sizes[right] += sizes[left]
			} else {
				parents[right] = left
				sizes[left] += sizes[right]
			}
		}
		history[index] = groups
	}
	return history
}

func find(parents []int, building int) int {
	root := building
	for parents[root] != root {
		parents[root] = parents[parents[root]]
		root = parents[root]
	}
	return root
}
