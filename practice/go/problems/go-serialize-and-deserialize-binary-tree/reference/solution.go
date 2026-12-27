package exercise

import (
	"strconv"
	"strings"
)

type Codec struct{}

func (c *Codec) Serialize(root *TreeNode) string {
	tokens := []string{}
	var write func(*TreeNode)
	write = func(node *TreeNode) {
		if node == nil {
			tokens = append(tokens, "#")
			return
		}
		tokens = append(tokens, strconv.Itoa(node.Val))
		write(node.Left)
		write(node.Right)
	}
	write(root)
	return strings.Join(tokens, ",")
}

func (c *Codec) Deserialize(data string) *TreeNode {
	tokens := strings.Split(data, ",")
	index := 0
	var read func() *TreeNode
	read = func() *TreeNode {
		token := tokens[index]
		index++
		if token == "#" {
			return nil
		}
		value, err := strconv.Atoi(token)
		if err != nil {
			panic(err)
		}
		node := &TreeNode{Val: value}
		node.Left = read()
		node.Right = read()
		return node
	}
	return read()
}
