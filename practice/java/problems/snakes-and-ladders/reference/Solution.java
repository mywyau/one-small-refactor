class Solution {
    public int snakesAndLadders(int[][] board) {
        int size = board.length;
        int finish = size * size;
        int[] queue = new int[finish];
        int[] distance = new int[finish + 1];
        distance[1] = 1;
        queue[0] = 1;
        int read = 0;
        int end = 1;
        while (read < end) {
            int square = queue[read];
            read += 1;
            if (square == finish) {
                return distance[square] - 1;
            }
            for (int landing = square + 1; landing < Math.min(square + 6, finish) + 1; landing++) {
                int offset = (landing - 1) / size;
                int column = (landing - 1) % size;
                if (offset % 2 == 1) {
                    column = size - 1 - column;
                }
                int destination = board[size - 1 - offset][column];
                if (destination == -1) {
                    destination = landing;
                }
                if (distance[destination] == 0) {
                    distance[destination] = distance[square] + 1;
                    queue[end] = destination;
                    end += 1;
                }
            }
        }
        return -1;
    }
}
