package exercise

type History[T any] struct{}

func (history *History[T]) Add(value T) {
	panic("Write your solution here")
}

func (history *History[T]) Get(index int) T {
	panic("Write your solution here")
}

func (history *History[T]) Size() int {
	panic("Write your solution here")
}
