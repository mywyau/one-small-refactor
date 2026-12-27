package exercise

import (
	"cmp"
	"testing"
)

func TestHigherValue(t *testing.T) {
	byLength := func(a, b string) int {
		return cmp.Compare(len(a), len(b))
	}
	var longer string = higher("owl", "lemur", byLength)
	expect(t, "lemur", longer)
	expect(t, "dog", higher("dog", "cat", byLength))
	expect(t, "elephant", higher("elephant", "fox", byLength))

	var larger int = higher(8, 3, cmp.Compare[int])
	expect(t, 8, larger)
	expect(t, 3, higher(8, 3, func(a, b int) int { return cmp.Compare(b, a) }))
}
