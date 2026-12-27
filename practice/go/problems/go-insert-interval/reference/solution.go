package exercise

func insert(intervals [][]int, newInterval []int) [][]int {
	result := make([][]int, len(intervals)+1)
	for row := range result {
		result[row] = make([]int, 0)
	}
	var read int = 0
	var count int = 0
	start := newInterval[0]
	end := newInterval[1]
	for read < len(intervals) && intervals[read][1] < start {
		result[count] = intervals[read]
		read += 1
		count += 1
	}
	for read < len(intervals) && intervals[read][0] <= end {
		start = min(start, intervals[read][0])
		end = max(end, intervals[read][1])
		read += 1
	}
	result[count] = []int{start, end}
	count += 1
	for read < len(intervals) {
		result[count] = intervals[read]
		count += 1
		read += 1
	}
	return result[:count]
}
