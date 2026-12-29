class Solution:
    def game_of_life(self, board: list[list[int]]) -> None:
        for row in range(len(board)):
            for col in range(len(board[row])):
                neighbours = 0
                for dr in range(-1, 2):
                    for dc in range(-1, 2):
                        r = row + dr
                        c = col + dc
                        if (dr != 0 or dc != 0) and r >= 0 and (r < len(board)) and (c >= 0) and (c < len(board[r])):
                            neighbours += board[r][c] & 1
                if neighbours == 3 or (neighbours == 2 and board[row][col] == 1):
                    board[row][col] |= 2
        for row in board:
            for col in range(len(row)):
                row[col] >>= 1
