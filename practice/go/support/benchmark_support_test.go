package exercise

import (
	"encoding/json"
	"fmt"
	"os"
	"sort"
	"testing"
)

func runBenchmark(t *testing.T, measure func(size int) float64) {
	t.Helper()
	if err := reportBenchmark(measure, []int{1024, 2048, 4096}); err != nil {
		t.Fatal(err)
	}
}

func reportBenchmark(measure func(size int) float64, sizes []int) error {
	for i := 0; i < 5; i++ {
		measure(sizes[0])
	}
	type sample struct {
		Size     int     `json:"size"`
		MedianMs float64 `json:"medianMs"`
	}
	var samples []sample
	for _, size := range sizes {
		times := make([]float64, 5)
		for i := range times {
			times[i] = measure(size)
		}
		sort.Float64s(times)
		samples = append(samples, sample{size, times[2]})
	}

	data, err := json.Marshal(samples)
	if err != nil {
		return err
	}
	if file := os.Getenv("OSR_BENCHMARK_FILE"); file != "" {
		return os.WriteFile(file, data, 0600)
	} else {
		fmt.Println(string(data))
	}
	return nil
}
