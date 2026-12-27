package exercise

func countComponents(n int, edges [][]int) int {
	parents := make([]int, n)
	sizes := make([]int, n)
	for nodeIndex := 0; nodeIndex < n; nodeIndex++ {
		parents[nodeIndex] = nodeIndex
		sizes[nodeIndex] = 1
	}
	groups := n
	for _, edge := range edges {
		left := find(parents, edge[0])
		right := find(parents, edge[1])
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
	}
	return groups
}

func find(parents []int, nodeIndex int) int {
	root := nodeIndex
	for parents[root] != root {
		parents[root] = parents[parents[root]]
		root = parents[root]
	}
	return root
}
