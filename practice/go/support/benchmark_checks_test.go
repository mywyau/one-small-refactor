package exercise

import (
	"fmt"
	"os"
	"sync"
	"testing"
	"time"
)

var osrClock struct {
	sync.Mutex
	active  bool
	depth   int
	calls   int
	start   time.Time
	elapsed time.Duration
	idle    chan struct{}
}

func osrBenchmarkEnter() func() {
	osrClock.Lock()
	if !osrClock.active {
		osrClock.Unlock()
		return func() {}
	}
	if osrClock.depth == 0 {
		osrClock.calls++
		osrClock.idle = make(chan struct{})
		osrClock.start = time.Now()
	}
	osrClock.depth++
	osrClock.Unlock()
	return osrBenchmarkLeave
}

func osrBenchmarkLeave() {
	end := time.Now()
	osrClock.Lock()
	defer osrClock.Unlock()
	osrClock.depth--
	if osrClock.depth == 0 {
		osrClock.elapsed += max(0, end.Sub(osrClock.start))
		close(osrClock.idle)
	}
}

func TestMain(m *testing.M) {
	measure := func(repetitions int) float64 {
		osrClock.Lock()
		osrClock.active = true
		osrClock.calls = 0
		osrClock.elapsed = 0
		osrClock.Unlock()
		for range repetitions {
			if status := m.Run(); status != 0 {
				os.Exit(status)
			}
		}

		osrClock.Lock()
		osrClock.active = false
		idle := osrClock.idle
		osrClock.Unlock()
		if idle != nil {
			select {
			case <-idle:
			case <-time.After(100 * time.Millisecond):
				panic("a checked solution call did not finish")
			}
		}
		osrClock.Lock()
		defer osrClock.Unlock()
		if osrClock.calls == 0 {
			panic("the checks did not call a measurable solution function")
		}
		return float64(osrClock.elapsed) / float64(time.Millisecond)
	}
	if err := reportBenchmark(measure, []int{1, 2, 4}); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}
