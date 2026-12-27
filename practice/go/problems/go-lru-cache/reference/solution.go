package exercise

import "container/list"

type cacheEntry struct {
	key   int
	value int
}

type LRUCache struct {
	capacity int
	order    *list.List
	entries  map[int]*list.Element
}

func NewLRUCache(capacity int) *LRUCache {
	return &LRUCache{capacity: capacity, order: list.New(), entries: make(map[int]*list.Element)}
}

func (l *LRUCache) Get(key int) int {
	entry, exists := l.entries[key]
	if !exists {
		return -1
	}
	l.order.MoveToFront(entry)
	return entry.Value.(cacheEntry).value
}

func (l *LRUCache) Put(key, value int) {
	if entry, exists := l.entries[key]; exists {
		entry.Value = cacheEntry{key: key, value: value}
		l.order.MoveToFront(entry)
		return
	}

	l.entries[key] = l.order.PushFront(cacheEntry{key: key, value: value})
	if l.order.Len() > l.capacity {
		oldest := l.order.Back()
		delete(l.entries, oldest.Value.(cacheEntry).key)
		l.order.Remove(oldest)
	}
}
