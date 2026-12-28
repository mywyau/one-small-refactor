package exercise

import (
	"testing"
	"time"
)

func TestSolutionBenchmark(t *testing.T) {
	measure := func(size int) float64 {
		words := make([]string, size)
		partners := make(map[string]string, size)
		for group := range size / 2 {
			var letters, reversed [5]byte
			code := group
			// Each place uses a disjoint alphabet so two groups cannot be anagrams.
			for place := range letters {
				letter := byte('a' + 5*place + code%5)
				letters[place] = letter
				reversed[len(reversed)-1-place] = letter
				code /= 5
			}
			first, second := string(letters[:]), string(reversed[:])
			words[group], words[size-1-group] = first, second
			partners[first], partners[second] = second, first
		}

		start := time.Now()
		answer := groupAnagrams(words)
		elapsed := time.Since(start)

		if len(answer) != size/2 {
			t.Fatalf("incorrect result at input size %d", size)
		}
		for _, group := range answer {
			if len(group) != 2 {
				t.Fatalf("incorrect group at input size %d", size)
			}
			partner, found := partners[group[0]]
			if !found || partner != group[1] {
				t.Fatalf("incorrect group at input size %d", size)
			}
			delete(partners, group[0])
			delete(partners, partner)
		}
		return float64(elapsed) / float64(time.Millisecond)
	}
	runBenchmark(t, measure)
}
