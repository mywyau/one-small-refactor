package exercise

import "testing"

func TestSortsInPlace(t *testing.T) {
	cases := []struct {
		name     string
		nums     []int
		expected []int
	}{
		{"unsorted values", []int{4, 2, 5, 1}, []int{1, 2, 4, 5}},
		{"duplicates and negative values", []int{3, -1, 3, 0, -1}, []int{-1, -1, 0, 3, 3}},
		{"already sorted", []int{-4, -2, 0, 2, 4}, []int{-4, -2, 0, 2, 4}},
		{"reverse order", []int{7, 6, 3, 1, -2, -5}, []int{-5, -2, 1, 3, 6, 7}},
		{"all values equal", []int{9, 9, 9, 9}, []int{9, 9, 9, 9}},
		{"single value", []int{-7}, []int{-7}},
		{"empty input", []int{}, []int{}},
	}
	for _, example := range cases {
		t.Run(example.name, func(t *testing.T) {
			selectionSort(example.nums)
			expect(t, example.expected, example.nums)
		})
	}
}
