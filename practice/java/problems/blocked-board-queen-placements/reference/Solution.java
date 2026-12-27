class Solution {
    public int countArrangements(int size, int[][] blocked) {
        int[] blockedColumns = new int[size];
        for (int[] square : blocked) {
            blockedColumns[square[0]] |= 1 << square[1];
        }
        return place(0, 0, 0, 0, (1 << size) - 1, blockedColumns);
    }

    private int place(int row, int used, int descending, int ascending, int full, int[] blocked) {
        if (row == blocked.length) {
            return 1;
        }
        int choices = full & ~(used | descending | ascending | blocked[row]);
        int total = 0;
        while (choices != 0) {
            int column = choices & -choices;
            choices ^= column;
            total += place(row + 1, used | column, (descending | column) << 1, (ascending | column) >> 1, full, blocked);
        }
        return total;
    }
}
