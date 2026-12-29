package exercise

type RandomizedSet struct{}

func NewRandomizedSet() *RandomizedSet {
	return &RandomizedSet{}
}

func (set *RandomizedSet) Insert(value int) bool {
	panic("implement Insert")
}

func (set *RandomizedSet) Remove(value int) bool {
	panic("implement Remove")
}

func (set *RandomizedSet) GetRandom() int {
	panic("implement GetRandom")
}
