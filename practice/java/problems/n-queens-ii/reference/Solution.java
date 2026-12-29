class Solution {
    public int totalNQueens(int n) {
        return countPlacements((1 << n) - 1, 0, 0, 0);
    }

    private int countPlacements(int full, int used, int down, int up) {
        if (used == full) {
            return 1;
        }
        int available = full & ~(used | down | up);
        int result = 0;
        while (available != 0) {
            int chosen = available & -available;
            available ^= chosen;
            result += countPlacements(full, used | chosen, (down | chosen) << 1, (up | chosen) >> 1);
        }
        return result;
    }
}
