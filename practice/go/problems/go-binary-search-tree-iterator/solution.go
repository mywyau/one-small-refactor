package exercise

type BSTIterator struct{}

func NewBSTIterator(root *TreeNode) *BSTIterator {
	return &BSTIterator{}
}

func (iterator *BSTIterator) Next() int {
	panic("implement Next")
}

func (iterator *BSTIterator) HasNext() bool {
	panic("implement HasNext")
}
