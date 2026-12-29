package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	anyOrder(t, []int{0, 9}, findSubstring("barfoofoofoobar", []string{"foo", "bar"}))
	anyOrder(t, []int{0, 1, 2}, findSubstring("aaaaaa", []string{"aa", "aa"}))
	anyOrder(t, []int{}, findSubstring("bluegreenred", []string{"blue", "blue"}))
	anyOrder(t, []int{0, 3}, findSubstring("catdogcat", []string{"cat", "dog"}))
}
