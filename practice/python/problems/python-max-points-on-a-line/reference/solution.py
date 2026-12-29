class Solution:
    def max_points(self, points: list[list[int]]) -> int:
        best = 0
        for anchor in range(len(points)):
            slopes = {}
            best = max(best, 1)
            for index in range(anchor + 1, len(points)):
                dx = points[index][0] - points[anchor][0]
                dy = points[index][1] - points[anchor][1]
                divisor = self.gcd(abs(dx), abs(dy))
                dx = dx // divisor
                dy = dy // divisor
                if dx < 0 or (dx == 0 and dy < 0):
                    dx = -dx
                    dy = -dy
                key = str(dx) + ':' + str(dy)
                count = slopes.get(key, 0) + 1
                slopes[key] = count
                best = max(best, count + 1)
        return best

    def gcd(self, a: int, b: int) -> int:
        first = a
        second = b
        while second != 0:
            remainder = first % second
            first = second
            second = remainder
        return first
