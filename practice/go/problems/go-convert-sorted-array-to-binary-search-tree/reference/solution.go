package exercise

func sortedArrayToBST(nums []int) *TreeNode {
	return build(nums, 0, len(nums))
}

func build(nums []int, start int, end int) *TreeNode {
	if start >= end {
		return nil
	}
	middle := start + (end-start)/2
	return &TreeNode{Val: nums[middle], Left: build(nums, start, middle), Right: build(nums, middle+1, end)}
}
