package exercise

type stackEntry struct {
	value   int
	minimum int
}

type MinStack struct {
	entries []stackEntry
}

func NewMinStack() *MinStack {
	return &MinStack{}
}

func (m *MinStack) Push(val int) {
	minimum := val
	if len(m.entries) > 0 {
		minimum = min(val, m.GetMin())
	}
	m.entries = append(m.entries, stackEntry{value: val, minimum: minimum})
}

func (m *MinStack) Pop() {
	m.entries = m.entries[:len(m.entries)-1]
}

func (m *MinStack) Top() int {
	return m.entries[len(m.entries)-1].value
}

func (m *MinStack) GetMin() int {
	return m.entries[len(m.entries)-1].minimum
}
