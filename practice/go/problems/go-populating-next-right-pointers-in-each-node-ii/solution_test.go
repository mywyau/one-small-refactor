package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	input1 := nextTree(1, nextTree(2, nil, &NextTreeNode{Val: 5}), nextTree(3, &NextTreeNode{Val: 6}, &NextTreeNode{Val: 7}))
	checkLinks(t, input1, connect(input1))
	input2 := &NextTreeNode{Val: 8}
	checkLinks(t, input2, connect(input2))
	var input3 *NextTreeNode
	checkLinks(t, input3, connect(input3))
	input4 := nextTree(1, nextTree(2, &NextTreeNode{Val: 3}, nil), nextTree(4, nil, &NextTreeNode{Val: 5}))
	checkLinks(t, input4, connect(input4))
}

func nextTree(value int, left, right *NextTreeNode) *NextTreeNode {
	return &NextTreeNode{Val: value, Left: left, Right: right}
}

func checkLinks(t *testing.T, expectedRoot, result *NextTreeNode) {
	t.Helper()
	if result != expectedRoot {
		t.Fatal("Return the original root")
	}
	if result == nil {
		return
	}
	level := []*NextTreeNode{result}
	for len(level) > 0 {
		next := []*NextTreeNode{}
		for index, node := range level {
			var neighbour *NextTreeNode
			if index+1 < len(level) {
				neighbour = level[index+1]
			}
			if node.Next != neighbour {
				t.Fatalf("Incorrect next pointer at node %d", node.Val)
			}
			if node.Left != nil {
				next = append(next, node.Left)
			}
			if node.Right != nil {
				next = append(next, node.Right)
			}
		}
		level = next
	}
}
