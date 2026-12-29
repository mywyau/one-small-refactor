package exercise

import "math/rand"

type RandomizedSet struct {
	values  []int
	indices map[int]int
}

func NewRandomizedSet() *RandomizedSet {
	return &RandomizedSet{indices: make(map[int]int)}
}

func (set *RandomizedSet) Insert(value int) bool {
	if _, exists := set.indices[value]; exists {
		return false
	}
	set.indices[value] = len(set.values)
	set.values = append(set.values, value)
	return true
}

func (set *RandomizedSet) Remove(value int) bool {
	index, exists := set.indices[value]
	if !exists {
		return false
	}
	lastIndex := len(set.values) - 1
	if index != lastIndex {
		last := set.values[lastIndex]
		set.values[index] = last
		set.indices[last] = index
	}
	set.values = set.values[:lastIndex]
	delete(set.indices, value)
	return true
}

func (set *RandomizedSet) GetRandom() int {
	return set.values[rand.Intn(len(set.values))]
}
