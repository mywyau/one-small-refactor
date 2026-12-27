import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] rangePeaks(int[] readings, int[][] operations) {
        int size = readings.length;
        int[] tree = new int[2 * size];
        for (int index = 0; index < size; index++) {
            tree[size + index] = readings[index];
        }
        for (int index = size - 1; index > 0; index--) {
            tree[index] = Math.max(tree[2 * index], tree[2 * index + 1]);
        }
        List<Integer> answers = new ArrayList<>();
        for (int[] operation : operations) {
            if (operation[0] == 0) {
                int index = size + operation[1];
                tree[index] = operation[2];
                index = index / 2;
                while (index > 0) {
                    tree[index] = Math.max(tree[2 * index], tree[2 * index + 1]);
                    index = index / 2;
                }
            } else {
                int left = size + operation[1];
                int right = size + operation[2] + 1;
                int peak = -1000001;
                while (left < right) {
                    if (left % 2 == 1) {
                        peak = Math.max(peak, tree[left]);
                        left += 1;
                    }
                    if (right % 2 == 1) {
                        right -= 1;
                        peak = Math.max(peak, tree[right]);
                    }
                    left = left / 2;
                    right = right / 2;
                }
                answers.add(peak);
            }
        }
        return answers.stream().mapToInt(Integer::intValue).toArray();
    }
}
