package exercise

type DetectSquares struct {
	columns map[int]map[int]int
}

func NewDetectSquares() *DetectSquares {
	return &DetectSquares{columns: make(map[int]map[int]int)}
}

func (d *DetectSquares) Add(point []int) {
	x, y := point[0], point[1]
	if d.columns[x] == nil {
		d.columns[x] = make(map[int]int)
	}
	d.columns[x][y]++
}

func (d *DetectSquares) Count(point []int) int {
	x, y := point[0], point[1]
	result := 0
	for otherY, frequency := range d.columns[x] {
		side := otherY - y
		if side != 0 {
			result += frequency * (d.oppositeCorners(x+side, y, otherY) + d.oppositeCorners(x-side, y, otherY))
		}
	}
	return result
}

func (d *DetectSquares) oppositeCorners(x, y, otherY int) int {
	column := d.columns[x]
	return column[y] * column[otherY]
}
