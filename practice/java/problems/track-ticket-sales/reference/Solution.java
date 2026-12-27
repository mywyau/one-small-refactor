import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] trackSales(int size, int[][] operations) {
        long[] tree = new long[size + 1];
        List<Integer> answers = new ArrayList<>();
        for (int[] operation : operations) {
            if (operation[0] == 0) {
                int index = operation[1] + 1;
                while (index <= size) {
                    tree[index] += (long) operation[2];
                    index += index & -index;
                }
            } else {
                long total = sumBefore(tree, operation[2] + 1) - sumBefore(tree, operation[1]);
                answers.add((int) total);
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }

    private long sumBefore(long[] tree, int end) {
        int index = end;
        long sumValue = 0;
        while (index > 0) {
            sumValue += tree[index];
            index -= index & -index;
        }
        return sumValue;
    }
}
