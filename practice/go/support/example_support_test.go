package exercise

import (
	"fmt"
	"os"
	"sync/atomic"
	"testing"
)

var osrExampleDepth atomic.Int32

func osrExampleEnter() bool {
	return osrExampleDepth.Add(1) == 1
}

func osrExampleLeave(outer bool, value any) {
	osrExampleDepth.Add(-1)
	if outer {
		fmt.Println(value)
		os.Exit(0)
	}
}

func TestMain(tests *testing.M) {
	if status := tests.Run(); status != 0 {
		os.Exit(status)
	}
	fmt.Fprintln(os.Stderr, "The exercise example did not call a solution function. Try a custom call in Debug inputs.")
	os.Exit(1)
}
