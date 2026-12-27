package exercise

func canCompleteCircuit(gas []int, cost []int) int {
	var start int = 0
	var tank int = 0
	var total int = 0
	for station := 0; station < len(gas); station++ {
		contribution := gas[station] - cost[station]
		total += contribution
		tank += contribution
		if tank < 0 {
			start = station + 1
			tank = 0
		}
	}
	if total < 0 {
		return -1
	}
	return start
}
