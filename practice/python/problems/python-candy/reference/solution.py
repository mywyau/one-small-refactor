class Solution:
    def candy(self, ratings: list[int]) -> int:
        minimums = [0] * len(ratings)
        for index in range(len(ratings)):
            minimums[index] = 1
            if index > 0 and ratings[index] > ratings[index - 1]:
                minimums[index] = minimums[index - 1] + 1
        total = 0
        for index in range(len(ratings) - 1, -1, -1):
            if index + 1 < len(ratings) and ratings[index] > ratings[index + 1]:
                minimums[index] = max(minimums[index], 1 + minimums[index + 1])
            total += minimums[index]
        return total
