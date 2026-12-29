package main

import (
	"fmt"
	"go/ast"
	"go/format"
	"go/parser"
	"go/token"
	"os"
	"sort"
	"strings"
)

func main() {
	file := os.Args[len(os.Args)-1]
	source, err := os.ReadFile(file)
	if err != nil {
		panic(err)
	}
	positions := token.NewFileSet()
	syntax, err := parser.ParseFile(positions, file, source, parser.ParseComments)
	if err != nil {
		panic(err)
	}
	if len(os.Args) > 2 && os.Args[len(os.Args)-2] == "--example" {
		instrumentExample(positions, syntax)
		return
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

func instrumentExample(positions *token.FileSet, syntax *ast.File) {
	var functions []*ast.FuncDecl
	hasMethod := false
	for _, declaration := range syntax.Decls {
		function, ok := declaration.(*ast.FuncDecl)
		if !ok || function.Body == nil || function.Name.Name == "init" {
			continue
		}
		functions = append(functions, function)
		hasMethod = hasMethod || function.Recv != nil
	}
	for _, function := range functions {
		constructor := hasMethod && function.Recv == nil && (strings.HasPrefix(function.Name.Name, "New") || function.Name.Name == "Constructor")
		enter := "osrExampleOuter := osrExampleEnter()"
		show := "osrExampleOuter"
		value := "nil"
		if constructor {
			enter = "osrExampleEnter()"
			show = "false"
		} else {
			value = exampleValue(function)
		}
		probe := "package exercise\nfunc _() {\n" +
			enter + "\n" +
			"defer func() {\n" +
			"if failure := recover(); failure != nil { osrExampleLeave(false, nil); panic(failure) };\n" +
			"osrExampleLeave(" + show + ", " + value + ")\n" +
			"}()\n}"
		file, err := parser.ParseFile(positions, "", probe, 0)
		if err != nil {
			panic(err)
		}
		function.Body.List = append(file.Decls[0].(*ast.FuncDecl).Body.List, function.Body.List...)
	}
	if err := format.Node(os.Stdout, positions, syntax); err != nil {
		panic(err)
	}
}

func exampleValue(function *ast.FuncDecl) string {
	var names []string
	if function.Type.Results != nil {
		for _, field := range function.Type.Results.List {
			if len(field.Names) == 0 {
				field.Names = []*ast.Ident{ast.NewIdent(fmt.Sprintf("osrExampleResult%d", len(names)))}
			}
			for i, name := range field.Names {
				if name.Name == "_" {
					name = ast.NewIdent(fmt.Sprintf("osrExampleResult%d", len(names)))
					field.Names[i] = name
				}
				names = append(names, name.Name)
			}
		}
	}
	if len(names) > 1 {
		return "[]any{" + strings.Join(names, ", ") + "}"
	}
	if len(names) == 1 {
		return names[0]
	}
	for _, param := range function.Type.Params.List {
		array, ok := param.Type.(*ast.ArrayType)
		if ok && array.Len == nil && len(param.Names) > 0 && param.Names[0].Name != "_" {
			return param.Names[0].Name
		}
	}
	return "nil"
}
