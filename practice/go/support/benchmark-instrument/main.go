package main

import (
	"fmt"
	"go/ast"
	"go/parser"
	"go/token"
	"os"
	"sort"
)

func main() {
	file := os.Args[len(os.Args)-1]
	source, err := os.ReadFile(file)
	if err != nil {
		panic(err)
	}
	positions := token.NewFileSet()
	syntax, err := parser.ParseFile(positions, file, source, 0)
	if err != nil {
		panic(err)
	}
	var offsets []int
	ast.Inspect(syntax, func(node ast.Node) bool {
		var body *ast.BlockStmt
		switch function := node.(type) {
		case *ast.FuncDecl:
			body = function.Body
		case *ast.FuncLit:
			body = function.Body
		}
		if body != nil {
			offsets = append(offsets, positions.Position(body.Lbrace).Offset+1)
		}
		return true
	})
	sort.Ints(offsets)
	previous := 0
	for _, offset := range offsets {
		_, _ = os.Stdout.Write(source[previous:offset])
		fmt.Print(" defer osrBenchmarkEnter()(); ")
		previous = offset
	}
	_, _ = os.Stdout.Write(source[previous:])
}
