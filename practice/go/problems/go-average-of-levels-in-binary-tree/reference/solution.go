package exercise

func averageOfLevels(root *TreeNode) []float64 {
	result := []float64{}
	queue := []*TreeNode{}
	if root != nil {
		queue = append(queue, root)
	}
	var read int = 0
	for read < len(queue) {
		end := len(queue)
		width := end - read
		var sumValue float64 = 0.0
		for read < end {
			nodeValue := queue[read]
			read += 1
			if nodeValue != nil {
				sumValue += float64(nodeValue.Val)
				if nodeValue.Left != nil {
					queue = append(queue, nodeValue.Left)
				}
				if nodeValue.Right != nil {
					queue = append(queue, nodeValue.Right)
				}
			}
		}
		result = append(result, sumValue/float64(width))
	}
	return result
}
