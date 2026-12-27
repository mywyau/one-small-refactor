package exercise

type History[T any] struct {
	entries []T
}

func (history *History[T]) Add(value T) {
	history.entries = append(history.entries, value)
}

func (history *History[T]) Get(index int) T {
	return history.entries[index]
}

func (history *History[T]) Size() int {
	return len(history.entries)
}
