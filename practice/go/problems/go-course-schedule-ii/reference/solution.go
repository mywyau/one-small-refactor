package exercise

func findOrder(numCourses int, prerequisites [][]int) []int {
	incoming := make([]int, numCourses)
	outgoing := make([]int, numCourses)
	for _, pair := range prerequisites {
		incoming[pair[0]] += 1
		outgoing[pair[1]] += 1
	}
	dependents := make([][]int, numCourses)
	for row := range dependents {
		dependents[row] = make([]int, 0)
	}
	for course := 0; course < numCourses; course++ {
		dependents[course] = make([]int, outgoing[course])
		outgoing[course] = 0
	}
	for _, pair := range prerequisites {
		dependents[pair[1]][outgoing[pair[1]]] = pair[0]
		outgoing[pair[1]] += 1
	}
	order := make([]int, numCourses)
	var next int = 0
	for course := 0; course < numCourses; course++ {
		if incoming[course] == 0 {
			order[next] = course
			next += 1
		}
	}
	var read int = 0
	for read < next {
		course := order[read]
		read += 1
		for _, dependent := range dependents[course] {
			incoming[dependent] -= 1
			if incoming[dependent] == 0 {
				order[next] = dependent
				next += 1
			}
		}
	}
	if next != numCourses {
		return []int{}
	}
	return order
}
