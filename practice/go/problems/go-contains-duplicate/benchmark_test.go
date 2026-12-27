package exercise

import (
	"encoding/json"
	"fmt"
	"os"
	"sort"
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

	for i := 0; i < 5; i++ {
		measure(1024)
	}
	type sample struct {
		Size     int     `json:"size"`
		MedianMs float64 `json:"medianMs"`
	}
	var samples []sample
	for _, size := range []int{1024, 2048, 4096} {
		times := make([]float64, 5)
		for i := range times {
			times[i] = measure(size)
		}
		sort.Float64s(times)
		samples = append(samples, sample{size, times[2]})
	}

	data, err := json.Marshal(samples)
	if err != nil {
		t.Fatal(err)
	}
	if file := os.Getenv("OSR_BENCHMARK_FILE"); file != "" {
		if err := os.WriteFile(file, data, 0600); err != nil {
			t.Fatal(err)
		}
	} else {
		fmt.Println(string(data))
	}
}
