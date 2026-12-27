package exercise

import "container/heap"

type numberHeap struct {
	values  []int
	reverse bool
}

func (h numberHeap) Len() int {
	return len(h.values)
}

func (h numberHeap) Less(i, j int) bool {
	if h.reverse {
		return h.values[i] > h.values[j]
	}
	return h.values[i] < h.values[j]
}

func (h numberHeap) Swap(i, j int) {
	h.values[i], h.values[j] = h.values[j], h.values[i]
}

func (h *numberHeap) Push(value any) {
	h.values = append(h.values, value.(int))
}

func (h *numberHeap) Pop() any {
	last := len(h.values) - 1
	value := h.values[last]
	h.values = h.values[:last]
	return value
}

type MedianFinder struct {
	lower numberHeap
	upper numberHeap
}

func NewMedianFinder() *MedianFinder {
	return &MedianFinder{lower: numberHeap{reverse: true}}
}

func (m *MedianFinder) AddNum(num int) {
	if m.lower.Len() == 0 || num <= m.lower.values[0] {
		heap.Push(&m.lower, num)
	} else {
		heap.Push(&m.upper, num)
	}
	if m.lower.Len() > m.upper.Len()+1 {
		heap.Push(&m.upper, heap.Pop(&m.lower))
	} else if m.upper.Len() > m.lower.Len() {
		heap.Push(&m.lower, heap.Pop(&m.upper))
	}
}

func (m *MedianFinder) FindMedian() float64 {
	if m.lower.Len() > m.upper.Len() {
		return float64(m.lower.values[0])
	}
	return (float64(m.lower.values[0]) + float64(m.upper.values[0])) / 2
}
