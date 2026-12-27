class Solution:
    def complete_rows(self, blocks: int) -> int:
        rows = 0
        next_row = 1
        while blocks >= next_row:
            blocks -= next_row
            rows += 1
            next_row += 1
        return rows
