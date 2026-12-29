package exercise

import "testing"

func TestExamplesAndEdgeCases(t *testing.T) {
	expect(t, []float64{6.0, 5.5, 6.0}, averageOfLevels(tree(6, tree(2, leaf(4), leaf(8)), leaf(9))))
	expect(t, []float64{-2.0, -2.0}, averageOfLevels(tree(-2, leaf(-5), leaf(1))))
	expect(t, []float64{8.0}, averageOfLevels(leaf(8)))
	expect(t, []float64{}, averageOfLevels(nil))
}
