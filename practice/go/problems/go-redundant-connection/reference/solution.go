package exercise

func findRedundantConnection(edges [][]int) []int {
	parents := make([]int, len(edges)+1)
	sizes := make([]int, len(parents))
	for nodeIndex := 0; nodeIndex < len(parents); nodeIndex++ {
		parents[nodeIndex] = nodeIndex
		sizes[nodeIndex] = 1
	}
	for _, edge := range edges {
		left := find(parents, edge[0])
		right := find(parents, edge[1])
		if left == right {
			return edge
		}
		if sizes[left] < sizes[right] {
			parents[left] = right
			sizes[right] += sizes[left]
		} else {
			parents[right] = left
			sizes[left] += sizes[right]
		}
	}
	return []int{}
}

func find(parents []int, nodeIndex int) int {
	root := nodeIndex
	for parents[root] != root {
		parents[root] = parents[parents[root]]
		root = parents[root]
	}
	return root
}
