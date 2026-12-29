class Solution:
    def find_min_arrow_shots(self, points: list[list[int]]) -> int:
        if len(points) == 0:
            return 0
        intervals = points.copy()
        intervals.sort(key=lambda row: row[1], reverse=False)
        arrows = 1
        position = intervals[0][1]
        for index in range(1, len(intervals)):
            if intervals[index][0] > position:
                position = intervals[index][1]
                arrows += 1
        return arrows
