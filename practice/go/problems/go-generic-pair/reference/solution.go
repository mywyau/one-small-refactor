package exercise

type Pair[L, R any] struct {
	left  L
	right R
}

func NewPair[L, R any](left L, right R) Pair[L, R] {
	return Pair[L, R]{left: left, right: right}
}

func (pair Pair[L, R]) Left() L {
	return pair.left
}

func (pair Pair[L, R]) Right() R {
	return pair.right
}

func (pair Pair[L, R]) Swap() Pair[R, L] {
	return NewPair(pair.right, pair.left)
}
