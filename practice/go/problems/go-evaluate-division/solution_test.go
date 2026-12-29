package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	nearArray(t, []float64{8.0, 0.125, 1.0, -1.0}, calcEquation([][]string{[]string{"a", "b"}, []string{"b", "c"}}, []float64{2.0, 4.0}, [][]string{[]string{"a", "c"}, []string{"c", "a"}, []string{"c", "c"}, []string{"a", "missing"}}))
	nearArray(t, []float64{-1.0, 0.2}, calcEquation([][]string{[]string{"p", "q"}, []string{"x", "y"}}, []float64{3.0, 5.0}, [][]string{[]string{"p", "y"}, []string{"y", "x"}}))
}

func nearArray(t *testing.T, expected, actual []float64) {
	t.Helper()
	expect(t, len(expected), len(actual))
	for index, value := range expected {
		near(t, value, actual[index])
	}
}
