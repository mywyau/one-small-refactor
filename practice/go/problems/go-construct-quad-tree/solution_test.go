package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	quadEq(t, &QuadNode{Val: false, IsLeaf: true}, construct([][]int{[]int{0}}))
	quadEq(t, &QuadNode{Val: true, IsLeaf: true}, construct([][]int{[]int{1, 1}, []int{1, 1}}))
	quadEq(t, &QuadNode{Val: false, IsLeaf: false, TopLeft: &QuadNode{Val: false, IsLeaf: true}, TopRight: &QuadNode{Val: true, IsLeaf: true}, BottomLeft: &QuadNode{Val: true, IsLeaf: true}, BottomRight: &QuadNode{Val: false, IsLeaf: true}}, construct([][]int{[]int{0, 1}, []int{1, 0}}))
	quadEq(t, &QuadNode{Val: false, IsLeaf: false, TopLeft: &QuadNode{Val: true, IsLeaf: true}, TopRight: &QuadNode{Val: false, IsLeaf: true}, BottomLeft: &QuadNode{Val: true, IsLeaf: true}, BottomRight: &QuadNode{Val: true, IsLeaf: true}}, construct([][]int{[]int{1, 1, 0, 0}, []int{1, 1, 0, 0}, []int{1, 1, 1, 1}, []int{1, 1, 1, 1}}))
}

func quadEq(t *testing.T, expected, actual *QuadNode) {
	t.Helper()
	if expected == nil || actual == nil {
		expect(t, expected, actual)
		return
	}
	expect(t, expected.IsLeaf, actual.IsLeaf)
	if expected.IsLeaf {
		expect(t, expected.Val, actual.Val)
	}
	quadEq(t, expected.TopLeft, actual.TopLeft)
	quadEq(t, expected.TopRight, actual.TopRight)
	quadEq(t, expected.BottomLeft, actual.BottomLeft)
	quadEq(t, expected.BottomRight, actual.BottomRight)
}
