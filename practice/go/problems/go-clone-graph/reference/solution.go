package exercise

func cloneGraph(node *GraphNode) *GraphNode {
	return copy(node, make(map[*GraphNode]*GraphNode))
}

func copy(node *GraphNode, copied map[*GraphNode]*GraphNode) *GraphNode {
	if node == nil {
		return nil
	}
	existing := copied[node]
	if existing != nil {
		return existing
	}
	cloned := &GraphNode{Val: node.Val}
	copied[node] = cloned
	for _, neighbour := range node.Neighbors {
		nextNode := copy(neighbour, copied)
		if nextNode != nil {
			cloned.Neighbors = append(cloned.Neighbors, nextNode)
		}
	}
	return cloned
}
