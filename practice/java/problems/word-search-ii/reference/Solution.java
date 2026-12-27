import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Solution {
    public List<String> findWords(char[][] board, String[] words) {
        if (board.length == 0 || board[0].length == 0) {
            return new ArrayList<>();
        }
        int capacity = 1;
        for (String word : words) {
            capacity += word.length();
        }
        int[][] children = new int[capacity][26];
        int[] wordIndex = new int[capacity];
        int nextNode = 1;
        for (int index = 0; index < words.length; index++) {
            int current = 0;
            String word = words[index];
            for (int position = 0; position < word.length(); position++) {
                int letter = (int) word.charAt(position) - (int) 'a';
                if (children[current][letter] == 0) {
                    children[current][letter] = nextNode;
                    nextNode += 1;
                }
                current = children[current][letter];
            }
            wordIndex[current] = index + 1;
        }
        String[] result = new String[words.length];
        int[] count = new int[1];
        int[] directions = new int[]{1, 0, -1, 0, 1};
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[0].length; column++) {
                search(board, words, children, wordIndex, directions, result, count, row, column, 0);
            }
        }
        return Arrays.asList(Arrays.copyOf(result, count[0]));
    }

    private void search(char[][] board, String[] words, int[][] children, int[] wordIndex, int[] directions, String[] result, int[] count, int row, int column, int parent) {
        char letter = board[row][column];
        if (letter == '#') {
            return;
        }
        int nextNode = children[parent][(int) letter - (int) 'a'];
        if (nextNode == 0) {
            return;
        }
        if (wordIndex[nextNode] > 0) {
            result[count[0]] = words[wordIndex[nextNode] - 1];
            count[0] += 1;
            wordIndex[nextNode] = 0;
        }
        board[row][column] = '#';
        for (int direction = 0; direction < 4; direction++) {
            int r = row + directions[direction];
            int c = column + directions[direction + 1];
            if (r >= 0 && r < board.length && c >= 0 && c < board[0].length) {
                search(board, words, children, wordIndex, directions, result, count, r, c, nextNode);
            }
        }
        board[row][column] = letter;
    }
}
