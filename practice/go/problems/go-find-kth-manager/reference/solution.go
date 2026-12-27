package exercise

func kthManagers(parents []int, queries [][]int) []int {
	jumps := make([][]int, 30)
	for row := range jumps {
		jumps[row] = make([]int, len(parents))
	}
	for employee := 0; employee < len(parents); employee++ {
		jumps[0][employee] = parents[employee]
	}
	for bit := 1; bit < len(jumps); bit++ {
		for employee := 0; employee < len(parents); employee++ {
			middle := jumps[bit-1][employee]
			jumps[bit][employee] = -1
			if middle != -1 {
				jumps[bit][employee] = jumps[bit-1][middle]
			}
		}
	}
	results := make([]int, len(queries))
	for index := 0; index < len(queries); index++ {
		employee := queries[index][0]
		levels := queries[index][1]
		var bit int = 0
		for levels > 0 && employee != -1 {
			if levels&1 != 0 {
				employee = jumps[bit][employee]
			}
			levels = levels >> 1
			bit += 1
		}
		results[index] = employee
	}
	return results
}
