package exercise

import "sort"

type entry struct {
	timestamp int
	value     string
}

type TimeMap struct {
	history map[string][]entry
}

func NewTimeMap() *TimeMap {
	return &TimeMap{history: make(map[string][]entry)}
}

func (t *TimeMap) Set(key, value string, timestamp int) {
	t.history[key] = append(t.history[key], entry{timestamp: timestamp, value: value})
}

func (t *TimeMap) Get(key string, timestamp int) string {
	entries := t.history[key]
	index := sort.Search(len(entries), func(i int) bool {
		return entries[i].timestamp > timestamp
	})
	if index == 0 {
		return ""
	}
	return entries[index-1].value
}
