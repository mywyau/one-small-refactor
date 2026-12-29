class Solution:
    def snakes_and_ladders(self, board: list[list[int]]) -> int:
        size = len(board)
        finish = size * size
        queue = [0] * finish
        distance = [0] * (finish + 1)
        distance[1] = 1
        queue[0] = 1
        read = 0
        end = 1
        while read < end:
            square = queue[read]
            read += 1
            if square == finish:
                return distance[square] - 1
            for landing in range(square + 1, min(square + 6, finish) + 1):
                offset = (landing - 1) // size
                column = (landing - 1) % size
                if offset % 2 == 1:
                    column = size - 1 - column
                destination = board[size - 1 - offset][column]
                if destination == -1:
                    destination = landing
                if distance[destination] == 0:
                    distance[destination] = distance[square] + 1
                    queue[end] = destination
                    end += 1
        return -1
