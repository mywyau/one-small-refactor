package exercise

type BSTIterator struct {
	pending []*TreeNode
}

func NewBSTIterator(root *TreeNode) *BSTIterator {
	iterator := &BSTIterator{}
	iterator.pushLeft(root)
	return iterator
}

func (iterator *BSTIterator) Next() int {
	last := len(iterator.pending) - 1
	node := iterator.pending[last]
	iterator.pending[last] = nil
	iterator.pending = iterator.pending[:last]
	iterator.pushLeft(node.Right)
	return node.Val
}

func (iterator *BSTIterator) HasNext() bool {
	return len(iterator.pending) > 0
}

func (iterator *BSTIterator) pushLeft(node *TreeNode) {
	for node != nil {
		iterator.pending = append(iterator.pending, node)
		node = node.Left
	}
}
