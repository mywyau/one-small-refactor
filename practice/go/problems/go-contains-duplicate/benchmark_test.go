package exercise

import (
	"testing"
	"time"
)

func TestSolutionBenchmark(t *testing.T) {
	measure := func(size int) float64 {
		nums := make([]int, size)
		for i := range nums {
			nums[i] = i * 7919 % size
		}
		start := time.Now()
		answer := containsDuplicate(nums)
		elapsed := time.Since(start)
		if answer {
			t.Fatalf("incorrect result at input size %d", size)
		}
		return float64(elapsed) / float64(time.Millisecond)
	}

	runBenchmark(t, measure)
}
