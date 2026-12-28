package exercise

import (
	"testing"
	"time"
)

func TestSolutionBenchmark(t *testing.T) {
	measure := func(size int) float64 {
		first, second := size-2, size-1
		nums := make([]int, size)
		for i := range first {
			nums[i] = first - 1 - i
		}
		nums[first], nums[second] = first, second
		target := nums[first] + nums[second]

		start := time.Now()
		answer := twoSum(nums, target)
		elapsed := time.Since(start)

		if len(answer) != 2 || !((answer[0] == first && answer[1] == second) || (answer[0] == second && answer[1] == first)) {
			t.Fatalf("incorrect result at input size %d", size)
		}
		return float64(elapsed) / float64(time.Millisecond)
	}
	runBenchmark(t, measure)
}
