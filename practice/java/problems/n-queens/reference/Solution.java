import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<String>> solveNQueens(int n) {
        int[] columns = new int[n];
        return place(0, n, columns, 0, 0, 0, new ArrayList<>());
    }

    private List<List<String>> place(int row, int size, int[] columns, int used, int descending, int ascending, List<List<String>> resultInput) {
        List<List<String>> result = resultInput;
        if (row == size) {
            List<String> board = new ArrayList<>();
            for (int queen : columns) {
                char[] line = new char[size];
                for (int column = 0; column < size; column++) {
                    line[column] = '.';
                }
                line[queen] = 'Q';
                board.add(new String(line, 0, line.length - 0));
            }
            result.add(board);
            return result;
        }
        int available = (1 << size) - 1 & ~(used | descending | ascending);
        while (available != 0) {
            int bit = available & -available;
            available ^= bit;
            int position = 0;
            while (1 << position != bit) {
                position += 1;
            }
            columns[row] = position;
            result = place(row + 1, size, columns, used | bit, (descending | bit) << 1, (ascending | bit) >> 1, result);
        }
        return result;
    }
}
