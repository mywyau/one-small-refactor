package exercise

type Pair[L, R any] struct{}

func NewPair[L, R any](left L, right R) Pair[L, R] {
	panic("Write your solution here")
}

func (pair Pair[L, R]) Left() L {
	panic("Write your solution here")
}

func (pair Pair[L, R]) Right() R {
	panic("Write your solution here")
}

func (pair Pair[L, R]) Swap() Pair[R, L] {
	panic("Write your solution here")
}
