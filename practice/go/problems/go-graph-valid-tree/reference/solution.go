package exercise

func validTree(n int, edges [][]int) bool {
	if len(edges) != n-1 {
		return false
	}
	parents := make([]int, n)
	sizes := make([]int, n)
	for nodeIndex := 0; nodeIndex < n; nodeIndex++ {
		parents[nodeIndex] = nodeIndex
		sizes[nodeIndex] = 1
	}
	for _, edge := range edges {
		left := find(parents, edge[0])
		right := find(parents, edge[1])
		if left == right {
			return false
		}
		if sizes[left] < sizes[right] {
			parents[left] = right
			sizes[right] += sizes[left]
		} else {
			parents[right] = left
			sizes[left] += sizes[right]
		}
	}
	return true
}

func find(parents []int, nodeIndex int) int {
	root := nodeIndex
	for parents[root] != root {
		parents[root] = parents[parents[root]]
		root = parents[root]
	}
	return root
}
