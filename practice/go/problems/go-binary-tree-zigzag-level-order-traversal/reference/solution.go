package exercise

func zigzagLevelOrder(root *TreeNode) [][]int {
	result := [][]int{}
	queue := []*TreeNode{}
	if root != nil {
		queue = append(queue, root)
	}
	var read int = 0
	var forward bool = true
	for read < len(queue) {
		end := len(queue)
		width := end - read
		values := make([]int, width)
		for index := 0; index < width; index++ {
			current := queue[read]
			read += 1
			if current != nil {
				if forward {
					values[index] = current.Val
				} else {
					values[width-1-index] = current.Val
				}
				if current.Left != nil {
					queue = append(queue, current.Left)
				}
				if current.Right != nil {
					queue = append(queue, current.Right)
				}
			}
		}
		level := []int{}
		for _, value := range values {
			level = append(level, value)
		}
		result = append(result, level)
		forward = !forward
	}
	return result
}
