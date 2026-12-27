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

type KthLargest struct {
	k       int
	largest numberHeap
}

func NewKthLargest(k int, nums []int) *KthLargest {
	stream := &KthLargest{k: k}
	for _, value := range nums {
		stream.Add(value)
	}
	return stream
}

func (k *KthLargest) Add(val int) int {
	heap.Push(&k.largest, val)
	if k.largest.Len() > k.k {
		heap.Pop(&k.largest)
	}
	return k.largest.values[0]
}
