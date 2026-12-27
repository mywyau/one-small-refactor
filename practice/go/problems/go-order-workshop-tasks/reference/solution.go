package exercise

func scheduleTasks(tasks int, prerequisites [][]int) []int {
	incoming := make([]int, tasks)
	outgoing := make([]int, tasks)
	for _, pair := range prerequisites {
		incoming[pair[0]] += 1
		outgoing[pair[1]] += 1
	}
	dependents := make([][]int, tasks)
	for row := range dependents {
		dependents[row] = make([]int, 0)
	}
	for task := 0; task < tasks; task++ {
		dependents[task] = make([]int, outgoing[task])
		outgoing[task] = 0
	}
	for _, pair := range prerequisites {
		prerequisite := pair[1]
		dependents[prerequisite][outgoing[prerequisite]] = pair[0]
		outgoing[prerequisite] += 1
	}
	ready := make([][]int, tasks)
	for row := range ready {
		ready[row] = make([]int, 0)
	}
	var size int = 0
	for task := 0; task < tasks; task++ {
		if incoming[task] == 0 {
			heapPush(ready, size, []int{task})
			size += 1
		}
	}
	order := make([]int, tasks)
	var count int = 0
	for size > 0 {
		task := heapPop(ready, size)[0]
		size -= 1
		order[count] = task
		count += 1
		for _, dependent := range dependents[task] {
			incoming[dependent] -= 1
			if incoming[dependent] == 0 {
				heapPush(ready, size, []int{dependent})
				size += 1
			}
		}
	}
	if count != tasks {
		return []int{}
	}
	return order
}

func heapPush(heap [][]int, size int, entry []int) {
	index := size
	for index > 0 {
		parent := (index - 1) / 2
		if heap[parent][0] <= entry[0] {
			heap[index] = entry
			return
		}
		heap[index] = heap[parent]
		index = parent
	}
	heap[0] = entry
}

func heapPop(heap [][]int, size int) []int {
	smallest := heap[0]
	last := heap[size-1]
	remaining := size - 1
	var index int = 0
	var child int = 1
	for child < remaining {
		if child+1 < remaining && heap[child+1][0] < heap[child][0] {
			child += 1
		}
		if last[0] <= heap[child][0] {
			heap[index] = last
			return smallest
		}
		heap[index] = heap[child]
		index = child
		child = 2*index + 1
	}
	heap[index] = last
	return smallest
}
