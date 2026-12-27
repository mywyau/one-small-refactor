package exercise

import (
	"os"
	"strconv"
	"testing"
	"time"
)

func TestMain(m *testing.M) {
	start := time.Now()
	status := m.Run()
	elapsed := time.Since(start).Nanoseconds()
	if status == 0 {
		if err := os.WriteFile(os.Getenv("OSR_CHECK_TIMING_FILE"), []byte(strconv.FormatInt(elapsed, 10)), 0600); err != nil {
			panic(err)
		}
	}
	os.Exit(status)
}
