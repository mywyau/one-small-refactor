package exercise

func countRoutes(tasks int, links [][]int, start int, finish int) int {
	incoming := make([]int, tasks)
	degree := make([]int, tasks)
	for _, link := range links {
		degree[link[0]] += 1
		incoming[link[1]] += 1
	}
	nextTasks := make([][]int, tasks)
	for row := range nextTasks {
		nextTasks[row] = make([]int, 0)
	}
	for task := 0; task < tasks; task++ {
		nextTasks[task] = make([]int, degree[task])
		degree[task] = 0
	}
	for _, link := range links {
		origin := link[0]
		nextTasks[origin][degree[origin]] = link[1]
		degree[origin] += 1
	}
	paths := make([]int, tasks)
	paths[start] = 1
	queue := make([]int, tasks)
	var next int = 0
	for task := 0; task < tasks; task++ {
		if incoming[task] == 0 {
			queue[next] = task
			next += 1
		}
	}
	var read int = 0
	for read < next {
		task := queue[read]
		read += 1
		for _, neighbor := range nextTasks[task] {
			paths[neighbor] = (paths[neighbor] + paths[task]) % 1000000007
			incoming[neighbor] -= 1
			if incoming[neighbor] == 0 {
				queue[next] = neighbor
				next += 1
			}
		}
	}
	return paths[finish]
}
